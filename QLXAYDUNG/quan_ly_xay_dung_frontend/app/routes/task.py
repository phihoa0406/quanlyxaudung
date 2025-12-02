import requests
from flask import Blueprint, render_template, request, redirect, url_for

bp = Blueprint("task", __name__, url_prefix="/task")

# ===== DANH SÁCH CÔNG VIỆC =====
@bp.route("/<int:project_id>")
def task_list(project_id):
    api_url = f"http://localhost:3457/api/projects/{project_id}/tasks"

    try:
        response = requests.get(api_url, timeout=1)

        if response.status_code != 200:
            raise Exception("API lỗi")

        raw_tasks = response.json()

        tasks = []
        for t in raw_tasks:
            tasks.append({
                "Task_ID": t.get("idTask"),
                "Task_Name": t.get("nameTask"),
                "Description": t.get("description") or t.get("Description")
            })

    except Exception as e:
        print("Không gọi được API Task:", e)

        tasks = [
            {"Task_ID": 1, "Task_Name": "Chuẩn bị mặt bằng", "Description": "Dọn dẹp và giải phóng mặt bằng"},
            {"Task_ID": 2, "Task_Name": "Thi công móng", "Description": "Đào đất và đổ bê tông móng"},
            {"Task_ID": 3, "Task_Name": "Lắp dựng khung", "Description": "Dựng cột và dầm thép"}
        ]

    return render_template("task_list.html", tasks=tasks, project_id=project_id)



# ===== CHI TIẾT CÔNG VIỆC =====
@bp.route("/detail/<int:task_id>")
def task_detail(task_id):
    api_url = f"http://localhost:3457/api/tasks/{task_id}"

    try:
        response = requests.get(api_url, timeout=1)

        if response.status_code != 200:
            raise Exception("API lỗi")

        raw = response.json()

        task = {
            "idTask": raw.get("idTask"),
            "nameTask": raw.get("nameTask"),
            "description": raw.get("description") or raw.get("Description"),
            "startDate": raw.get("startDate"),
            "endDate": raw.get("endDate"),
            "progress": raw.get("progress"),
            "assignee": {
                "id": raw.get("assignee", {}).get("id"),
                "username": raw.get("assignee", {}).get("username")
            }
        }

    except Exception as e:
        print("Không lấy được Task detail:", e)

        task = {
            "idTask": task_id,
            "nameTask": "Thiết kế UI",
            "description": "Thiết kế giao diện hoàn chỉnh cho trang chủ",
            "startDate": "2025-01-01",
            "endDate": "2025-01-05",
            "progress": 50.00,
            "assignee": {
                "id": 10,
                "username": "admin"
            }
        }

    return render_template("task_detail.html", task=task)

@bp.route("/add/<int:project_id>", methods=["GET", "POST"])
def add_task(project_id):
    if request.method == "POST":
        # Lấy dữ liệu từ form
        nameTask = request.form.get("nameTask")
        description = request.form.get("description")
        startDate = request.form.get("startDate")
        endDate = request.form.get("endDate")
        progress = request.form.get("progress") or 0
        assigneeId = request.form.get("assigneeId")

        # JSON gửi lên backend Java
        task_data = {
            "nameTask": nameTask,
            "description": description,
            "startDate": startDate,
            "endDate": endDate,
            "progress": float(progress),
            "assignee": {"id": int(assigneeId)},
            "project": {"projectId": project_id}
        }

        try:
            api_url = "http://localhost:3457/api/tasks"
            response = requests.post(api_url, json=task_data, timeout=2)

            if response.status_code == 200 or response.status_code == 201:
                print("Thêm công việc thành công!")
                return redirect(f"/task/{project_id}")
            else:
                print("Backend trả về lỗi:", response.text)

        except Exception as e:
            print("Không kết nối được backend:", e)
            # fallback: không lưu được -> quay lại list
            return redirect(f"/task/{project_id}")

    # Render form add_task
    return render_template("add_task.html", project_id=project_id)
