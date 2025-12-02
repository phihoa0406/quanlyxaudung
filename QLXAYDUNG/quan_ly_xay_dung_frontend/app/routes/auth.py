import requests
from flask import Blueprint, render_template, request, redirect, url_for, flash, session

bp = Blueprint("auth", __name__)

# URL API backend Java
BACKEND_LOGIN_URL = "http://localhost:3457/api/users/login"

# Fallback khi backend tắt
fallback_users = {"admin": "123456", "user1": "pass123"}


@bp.route("/login", methods=["GET", "POST"])
def login():
    if request.method == "POST":
        username = request.form.get("username")
        password = request.form.get("password")
        region = request.form.get("region")  # FE phải thêm ô chọn region ở form login.html

        if not region:
            flash("Vui lòng chọn region!", "warning")
            return render_template("login.html")

        # ---------------------------
        # 1) GỌI API LOGIN BACKEND
        # ---------------------------
        try:
            response = requests.post(
                BACKEND_LOGIN_URL,
                params={      # Backend yêu cầu request param
                    "username": username,
                    "password": password,
                    "region": region
                },
                timeout=1
            )

            data = response.json()

            # Backend trả về user hoặc null
            if response.status_code == 200 and data:
                session["user"] = username
                session["region"] = region
                full_name = data.get("firstName", "") + " " + data.get("lastName", "")
                session["user_name"] = full_name.strip()
                session["user_role"] = data.get("roles", [])
                flash("Đăng nhập thành công!", "success")
                print("user", data)
                print("Session user_name =", session["user_name"])
                print("Session user_role =", session["user_role"])
                return redirect(url_for("auth.select_db"))

            flash("Sai username hoặc mật khẩu!", "danger")
            # return redirect(url_for("home.index"))

        except Exception as e:
            # ---------------------------------
            # 2) BACKEND KHÔNG PHẢN HỒI → fallback
            # ---------------------------------
            print("Backend không phản hồi:", e)

            # if username in fallback_users and fallback_users[username] == password:
            #     session["user"] = username
            #     session["region"] = region
            #     flash("Đăng nhập bằng dữ liệu giả (backend tắt).", "warning")
            #     return redirect(url_for("auth.select_db"))
            # else:
            #     flash("Sai username hoặc mật khẩu!", "danger")
            #     return redirect(url_for("home.index"))


    return render_template("login.html")


@bp.route("/logout")
def logout():
    session.pop("user", None)
    session.pop("region", None)
    flash("Đã đăng xuất.", "info")
    return redirect(url_for("auth.login"))


@bp.route("/select-db", methods=["GET", "POST"])
def select_db():
    if "user" not in session:
        return redirect(url_for("auth.login"))

    if request.method == "POST":
        session["db_mode"] = request.form.get("db_mode")
        print("dbn tại:", session.get("db_mode"))
        return redirect(url_for("home.index"))
    
    return render_template("select_db.html")
