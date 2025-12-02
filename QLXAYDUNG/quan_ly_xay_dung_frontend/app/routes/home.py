from flask import Blueprint, render_template, session, redirect, url_for, flash, request
import requests
from config import IP_REGION

bp = Blueprint("home", __name__)


# Mock data (khi BE chết)
MOCK_PROJECTS = [
    {
        "idProject": 1,
        "projectName": "Xây dựng Chung cư ABC",
        "location": "TP NAM",
        "status": True,
        "startDate": "2025-01-10",
        "description": "Dự án thành phố mới, 20 tầng."
    },
    {
        "idProject": 2,
        "projectName": "Cầu vượt Bắc Sơn",
        "location": "Hà Nội",
        "status": False,
        "startDate": "2025-03-05",
        "description": "Cầu vượt 4 làn xe."
    }
]

@bp.route("/")
def index():
    if "user" not in session:
        flash("Vui lòng đăng nhập trước.", "warning")
        return redirect(url_for("auth.login"))

    region = session.get("region", "BAC")  # mặc định BAC

    # Lấy IP theo region
    backend_ip = IP_REGION.get(region, "localhost")

    backend_url = f"http://{backend_ip}:3457/api/projects"
    params = {"region": region}

    try:
        res = requests.get(backend_url, params=params, timeout=1)

        if res.status_code == 200:
            projects = res.json()
        else:
            projects = MOCK_PROJECTS
    except Exception as e:
        print("Không gọi được BE:", e)
        projects = MOCK_PROJECTS

    return render_template(
        "home.html",
        user=session["user"],
        projects=projects,
        db_mode=session.get("db_mode"),
        user_role=session.get("user_role"),
        region=region
    )

@bp.route("/add", methods=["GET", "POST"])
def add_project():
    if "user" not in session:
        flash("Vui lòng đăng nhập trước.", "warning")
        return redirect(url_for("auth.login"))

    if request.method == "POST":
        # Lấy dữ liệu từ form
        projectName = request.form.get("projectName")
        location = request.form.get("location")
        startDate = request.form.get("startDate")
        endDate = request.form.get("endDate")
        status = int(request.form.get("status"))   # TRẢ VỀ 1 HOẶC 0
        budget = float(request.form.get("budget"))

        # JSON gửi lên backend
        project_data = {
            "projectName": projectName,
            "location": location,
            "startDate": startDate,
            "endDate": endDate,
            "status": status,
            "budget": budget
        }

        try:
            region = session.get("region", "BAC")   # nếu chưa có thì mặc định BAC
            backend_ip = IP_REGION.get(region, "localhost")
            api_url = f"http://{backend_ip}:3457/api/projects/add?region={region}"
            response = requests.post(api_url, json=project_data, timeout=2)

            if response.status_code in (200, 201):
                flash("Thêm dự án thành công!", "success")
                return redirect(url_for("home.index"))
            else:
                flash("Backend trả lỗi khi thêm dự án!", "danger")

        except Exception as e:
            print("API lỗi:", e)
            flash("Không thể kết nối backend!", "danger")

    return render_template("add_project.html")

@bp.route("/select-db/<region>")
def select_db(region):
    region = region.upper()

    if region not in ["BAC", "NAM"]:
        flash("Miền không hợp lệ!", "danger")
        return redirect(url_for("home.index"))

    # Lưu region vào session
    session["region"] = region

    # flash(f"Đã chuyển sang cơ sở {region}", "success")
    return redirect(url_for("home.index"))
