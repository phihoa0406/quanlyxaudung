import requests
from flask import Blueprint, render_template, request, redirect, url_for, flash, session

bp = Blueprint("use", __name__, url_prefix="/users")

# Backend base URL (sửa nếu cần)
BACKEND_BASE = "http://localhost:3457/api/users"

# Timeout cho requests
REQ_TIMEOUT = 2


def get_region_or_redirect():
    """Trả về region từ session hoặc None nếu chưa có."""
    return session.get("region")


@bp.route("/", methods=["GET"])
def list_users():
    # Kiểm tra đăng nhập / region
    if "user" not in session:
        flash("Vui lòng đăng nhập trước.", "warning")
        return redirect(url_for("auth.login"))

    region = get_region_or_redirect()
    if not region:
        flash("Vui lòng chọn region trước.", "warning")
        return redirect(url_for("auth.select_db"))
    # Gọi backend để lấy danh sách user
    users = []
    try:
        resp = requests.get(f"{BACKEND_BASE}/all", params={"region": region}, timeout=REQ_TIMEOUT)
        if resp.status_code == 200:
            users = resp.json() or []
            print("Danh sách user từ backend:", users)
        else:
            flash(f"Lấy danh sách user thất bại (status {resp.status_code}).", "danger")
    except Exception as e:
        print("Lỗi khi lấy user từ backend:", e)
        flash("Không thể kết nối backend để lấy danh sách user.", "danger")

    return render_template("users.html", users=users, region=region)


@bp.route("/add", methods=["POST"])
def add_user():
    if "user" not in session:
        flash("Vui lòng đăng nhập.", "warning")
        return redirect(url_for("auth.login"))

    region = get_region_or_redirect()
    if not region:
        flash("Vui lòng chọn region.", "warning")
        return redirect(url_for("auth.select_db"))

    username = request.form.get("username")
    password = request.form.get("password")
    firstName = request.form.get("firstName")
    lastName = request.form.get("lastName")
    role = request.form.get("role")

    if not username or not password:
        flash("Vui lòng nhập username và password.", "warning")
        return redirect(url_for("use.list_users"))

    # -------- CHỈNH JSON CHO BACKEND NHẬN ĐÚNG --------
    payload = {
        "username": username,
        "password": password,
        "firstName": firstName ,
        "lastName": lastName,
        "role": int(role) if role and role.isdigit() else 3
    }

    print("JSON gửi backend:", payload)
    print("Region:", region)
    # -------- CHỈNH URL GỌI ĐÚNG CHUẨN --------
    url = f"{BACKEND_BASE}/save"

    params = {
        "option": "create",
        "region": region
    }

    headers = {
        "Content-Type": "application/json"
    }
    try:
        resp = requests.post(
            url,
            params=params,
            json=payload,
            headers=headers,
            timeout=REQ_TIMEOUT
        )

        print("Kết quả backend:", resp.status_code, resp.text)

        if resp.status_code in (200, 201):
            flash("Thêm user thành công.", "success")
        else:
            try:
                msg = resp.json()
            except:
                msg = resp.text
            flash(f"Thêm user thất bại: {msg}", "danger")

    except Exception as e:
        print("Lỗi khi gọi API add user:", e)
        flash("Không thể kết nối backend để thêm user.", "danger")

    return redirect(url_for("use.list_users"))



@bp.route("/delete/<int:user_id>", methods=["POST"])
def delete_user(user_id):
    # Xoá user --> DELETE /api/users/{id}?region=...
    if "user" not in session:
        flash("Vui lòng đăng nhập.", "warning")
        return redirect(url_for("auth.login"))

    region = get_region_or_redirect()
    if not region:
        flash("Vui lòng chọn region.", "warning")
        return redirect(url_for("auth.select_db"))

    try:
        resp = requests.delete(f"{BACKEND_BASE}/{user_id}", params={"region": region}, timeout=REQ_TIMEOUT)
        if resp.status_code == 200:
            flash("Xóa user thành công.", "success")
        else:
            try:
                msg = resp.json()
            except:
                msg = resp.text
            flash(f"Xóa user thất bại: {msg}", "danger")
    except Exception as e:
        print("Lỗi khi gọi API delete user:", e)
        flash("Không thể kết nối backend để xóa user.", "danger")

    return redirect(url_for("use.list_users"))

@bp.route("/test-backend")
def test_backend():
    region = session.get("region", "BAC")  # region tạm
    try:
        resp = requests.get(f"{BACKEND_BASE}/all", params={"region": region}, timeout=2)
        return f"Status: {resp.status_code}<br>Response: {resp.text}"
    except Exception as e:
        return f"Không thể kết nối Backend: {e}"
