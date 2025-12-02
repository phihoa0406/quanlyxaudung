import requests
from flask import Blueprint, render_template, session
from config import IP_REGION

bp = Blueprint("project", __name__)

@bp.route("/project/<int:id>")
def project_detail(id):
    region = session.get("region")
    backend_ip = IP_REGION.get(region, "localhost")
    # API lấy project
    api_project = f"http://{backend_ip}:3457/api/projects/{id}?region={region}"

    # API lấy phase
    api_phase = f"http://{backend_ip}:3457/api/phases?region={region}&idProject={id}"

    try:
        # --- Lấy project ---
        res_project = requests.get(api_project, timeout=1)
        data = res_project.json()

        project = {
            "id": data.get("idProject"),
            "projectName": data.get("projectName"),
            "location": data.get("location"),
            "budget": data.get("budget"),
            "status": "Đang thực hiện" if data.get("status") else "Tạm hoãn",
            "startDate": data.get("startDate", "")[:10],
            "endDate": data.get("endDate", "")[:10],
        }

        # --- Lấy danh sách phase ---
        res_phase = requests.get(api_phase, timeout=1)
        phases = res_phase.json() if res_phase.status_code == 200 else []

    except Exception as e:
        print("API lỗi:", e)

        # fallback project
        project = {
            "id": id,
            "projectName": "Dự án mẫu",
            "location": "HCM",
            "startDate": "2024-01-01",
            "endDate": "2024-12-31",
            "status": "Đang triển khai",
            "budget": "-"
        }

        phases = []

    return render_template("project_detail.html", project=project, phases=phases,db_mode=session.get("db_mode"), user_role=session.get("user_role"))

@bp.route("/project/delete/<int:id>", methods=["POST", "GET"])
def delete_project(id):
    region = session.get("region", "BAC")
    backend_ip = IP_REGION.get(region, "localhost")

    api_delete = f"http://{backend_ip}:3457/api/projects/{id}?region={region}"

    try:
        res = requests.delete(api_delete, timeout=2)

        if res.status_code in (200, 204):
            print("Xoá thành công!")
        else:
            print("Backend trả lỗi khi xoá:", res.text)

    except Exception as e:
        print("API lỗi khi xoá project:", e)

    # → quay về trang chủ
    from flask import redirect, url_for, flash
    flash("Đã xoá dự án.", "success")
    return redirect(url_for("home.index"))
