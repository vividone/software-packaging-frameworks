# Software Packaging in Popular Frameworks

End-to-end software packaging, deterministic dependency locking, Semantic Versioning (`1.2.0`), externalized environment configurations (`dev` vs. `staging`), distributable artifact generation, and dependency security auditing across **Node.js (npm)**, **Python (Django)**, and **Java (Spring Boot + Maven)** on **Ubuntu 26.04.1 LTS**.

---

## Repository Structure
- `README.md` — Architectural documentation, packaging commands, SemVer strategy, environment matrix, sample outputs, and security audit summary.
- `node-service/` — Express API packaged with `package.json`, `package-lock.json`, externalized `.env` profiles, and bundled `.tgz` tarball (`dist/vividone-inventory-api-1.2.0.tgz`).
- `django-service/` — Django service packaged with `pyproject.toml`, pinned `requirements.txt`, environment-aware `settings.py`, and PEP 517 wheel (`dist/billing_django_service-1.2.0-py3-none-any.whl`).
- `springboot-service/` — Spring Boot 3.4 application packaged with `pom.xml`, Spring Profiles (`application-dev.properties`, `application-staging.properties`), and executable fat JAR (`target/orders-springboot-service-1.2.0.jar`).
- `screenshots/` — Visual verification of distributable artifacts, multi-environment runs, and security audits.

---

## 1. Dependency Management & Deterministic Locking

### Key Concepts
* **Manifests vs. Lockfiles:** High-level manifests (`package.json`, `pyproject.toml`, `pom.xml`) declare direct dependencies and acceptable version ranges (e.g., `^4.21.1`). Because transitive sub-dependencies can introduce breaking changes or supply-chain risks if resolved dynamically at deploy time, deterministic lockfiles (`package-lock.json`, pinned `requirements.txt` via `pip freeze`, and Maven parent BOM resolution) freeze exact cryptographic hashes and version trees so every build is 100% reproducible.

| Ecosystem | Dependency Manifest | Lock / Pin Mechanism | Build & Package Command | Distributable Artifact |
| :--- | :--- | :--- | :--- | :--- |
| **Node.js** | `node-service/package.json` | `package-lock.json` | `npm install && npm run package` | `dist/vividone-inventory-api-1.2.0.tgz` |
| **Python / Django** | `django-service/pyproject.toml` | `requirements.txt` (`==`) | `python3 -m build --wheel` | `dist/billing_django_service-1.2.0-py3-none-any.whl` |
| **Java / Spring Boot** | `springboot-service/pom.xml` | `spring-boot-starter-parent` BOM | `mvn -B -ntp clean package -DskipTests` | `target/orders-springboot-service-1.2.0.jar` |

---

## 2. Semantic Versioning (`MAJOR.MINOR.PATCH` — `v1.2.0`)

All three services standardize on **Semantic Versioning (`1.2.0`)** across `package.json`, `pyproject.toml`, `pom.xml`, and Git release tags:
* **`MAJOR` (`1`):** Incremented only when making incompatible API or schema changes that require downstream consumer updates.
* **`MINOR` (`2`):** Incremented when adding backward-compatible functionality (such as new `/health` telemetry endpoints or staging profile support).
* **`PATCH` (`0`):** Incremented for backward-compatible bug fixes and dependency security patches.
