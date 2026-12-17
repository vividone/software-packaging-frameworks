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

---

## 3. Environment Configuration Separation & Integrity Verification

### Key Concepts
* **Build Once, Deploy Anywhere (12-Factor Config):** Hardcoding database hosts, ports, or debug flags inside source code forces teams to rebuild separate artifacts per environment—invalidating QA testing. By injecting configuration at runtime via environment variables (`config/dev.env` vs. `config/staging.env`), `DJANGO_ENV`, and Spring Profiles (`--spring.profiles.active=dev|staging`), the exact same immutable `.tgz`, `.whl`, or `.jar` binary promotes safely from `development` to `staging`.

### Sample Multi-Environment Execution Output
```text
[NODE] @vividone/inventory-api v1.2.0 running in [development] on port 3001 (DB=dev-db.internal:5432)
[NODE] @vividone/inventory-api v1.2.0 running in [staging] on port 3002 (DB=staging-db.internal:5432)
[DJANGO] billing-django-service v1.2.0 | ENV=development | DEBUG=True | HOSTS=['localhost', '127.0.0.1']
[DJANGO] billing-django-service v1.2.0 | ENV=staging | DEBUG=False | HOSTS=['staging.averti.com.ng']
[SPRING-BOOT] orders-springboot-service v1.2.0 | PROFILE=dev | PORT=8081
[SPRING-BOOT] orders-springboot-service v1.2.0 | PROFILE=staging | PORT=8082
```

![Artifacts and Multi-Environment Execution](screenshots/01-artifacts-and-env-runs.png)

---

## 4. Dependency Security Audit Summary

Each ecosystem's dependency tree was audited against public CVE advisories prior to release:
* **Node.js (`npm audit --audit-level=moderate`):** Scanned `package-lock.json` across `express` and `dotenv` transitive dependencies; verified **0 moderate/high/critical vulnerabilities** (`found 0 vulnerabilities`).
* **Python / Django (`pip-audit -r requirements.txt`):** Audited pinned `Django==5.1.4` and `gunicorn==23.0.0` against the PyPI Vulnerability Advisory Database; verified **No known vulnerabilities found**.
* **Java / Spring Boot (`mvn dependency:tree`):** Verified all starter dependencies inherit patched transitive versions managed by `spring-boot-starter-parent:3.4.0`.

![Dependency Security Audits - Part 1](screenshots/02-dependency-audits-and-branch-1.png)
![Dependency Security Audits - Part 2](screenshots/02-dependency-audits-and-branch-2.png)

---

## Completion Checklist
- [x] **Task 1 — Define Dependencies:** Created `package.json`, `pyproject.toml`, `requirements.txt`, and `pom.xml`.
- [x] **Task 2 — Dependency Resolution & Locking:** Installed and locked dependency trees via `npm install`, `pip freeze`, and Maven.
- [x] **Task 3 — Semantic Versioning:** Configured uniform `1.2.0` SemVer metadata and tagged release `v1.2.0`.
- [x] **Task 4 — Separate Environment Configs:** Externalized `dev` and `staging` settings across `.env` files, `DJANGO_ENV`, and Spring Profiles.
- [x] **Task 5 — Build Distributable Artifacts:** Generated `.tgz` tarball, Python `.whl` wheel, and executable Spring Boot `.jar`.
- [x] **Task 6 — Verify Integrity Across Environments:** Smoke-tested every packaged artifact in both `development` and `staging` modes.
- [x] **Task 7 — Security Audit:** Executed `npm audit`, `pip-audit`, and `mvn dependency:tree` with zero unresolved vulnerabilities.
