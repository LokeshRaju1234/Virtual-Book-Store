# Ansible deployment files

- `deploy_bookstore.yml`: builds the Spring Boot JAR, verifies Docker and PostgreSQL, builds the image, deploys only the `app` service, checks the OpenAPI endpoint, and confirms the PostgreSQL container ID is unchanged.
- `inventory.yml.example`: example WinRM inventory. Copy it to `inventory.yml` and replace the Windows username and project path.

## Before running

1. Confirm WinRM is enabled and reachable from the Ubuntu control node.
2. Ensure the Windows host has Java 17, Maven 3.9.11, Docker Desktop, the project checkout, `docker-compose.yml`, and `.env`.
3. Update `app_directory`, `maven_executable`, and `ansible_user`.
4. Keep passwords, database credentials, JWT secrets, and other secrets out of Git. Use Ansible Vault for secret variables.
5. The playbook expects the Compose service name `app`, the PostgreSQL container name `bookstore_db`, image tag `virtual-bookstore:1.0`, and API URL `http://localhost:9090/v3/api-docs`.

## Validate and run

```bash
ansible-playbook -i inventory.yml deploy_bookstore.yml --syntax-check
ansible-playbook -i inventory.yml deploy_bookstore.yml --ask-pass
```

If credentials are stored in an encrypted vars file, add `--ask-vault-pass` and load that vars file from the playbook or inventory.

The inventory example uses HTTP WinRM with NTLM, matching the lab configuration. Use it only on a trusted isolated lab network; prefer HTTPS WinRM for production.
