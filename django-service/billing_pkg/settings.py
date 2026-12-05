import os
from billing_pkg import __version__

ENV_NAME = os.getenv("DJANGO_ENV", "development")
DEBUG = ENV_NAME == "development"
SECRET_KEY = os.getenv("DJANGO_SECRET_KEY", "dev-only-insecure-key")
ALLOWED_HOSTS = os.getenv("ALLOWED_HOSTS", "localhost,127.0.0.1").split(",")

def startup_check():
    print(f"[DJANGO] billing-django-service v{__version__} | ENV={ENV_NAME} | DEBUG={DEBUG} | HOSTS={ALLOWED_HOSTS}")

if __name__ == "__main__":
    startup_check()
