from flask import Blueprint, render_template, request, redirect, url_for, flash, session
import requests
from config import IP_REGION
bp = Blueprint("phase", __name__)

@bp.route("/phase/add/<int:project_id>", methods=["GET", "POST"])
def add_phase(project_id):
    region = session.get("region")

    if request.method == "POST":
        phaseName = request.form.get("phaseName")
        startDate = request.form.get("startDate")
        endDate = request.form.get("endDate")
        status = request.form.get("status")

        # JSON gửi sang backend
        payload = {
            "phaseName": phaseName,
            "startDate": startDate,
            "endDate": endDate,
            "status": status
        }
        backend_ip = IP_REGION.get(region, "localhost")
        api_url = f"http://{backend_ip}:3457/api/phases?region={region}&idProject={project_id}"


        try:
            response = requests.post(api_url, json=payload, timeout=2)

            if response.status_code in (200, 201):
                flash("Thêm giai đoạn thành công!", "success")
                return redirect(url_for("project.project_detail", id=project_id))
            else:
                flash("Backend trả lỗi khi thêm giai đoạn", "danger")

        except Exception as e:
            print("API lỗi:", e)
            flash("Không thể kết nối backend!", "danger")

    return render_template("add_phase.html", project_id=project_id)