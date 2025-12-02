from flask import Flask
from flask import session

def create_app():
    app = Flask(__name__)
    app.secret_key = "your_secret_key_here"

    # import routes
    from .routes import auth, home, project, user, task, phase
    app.register_blueprint(auth.bp)
    app.register_blueprint(home.bp)
    app.register_blueprint(project.bp)
    app.register_blueprint(task.bp)
    app.register_blueprint(user.bp)
    app.register_blueprint(phase.bp)
    return app