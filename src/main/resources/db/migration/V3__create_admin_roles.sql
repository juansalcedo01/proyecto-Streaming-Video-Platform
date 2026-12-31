CREATE TABLE permissions (
                             id VARCHAR(36) PRIMARY KEY,
                             name VARCHAR(100) NOT NULL UNIQUE,
                             description VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE roles (
                       id VARCHAR(36) PRIMARY KEY,
                       name VARCHAR(50) NOT NULL UNIQUE,
                       description VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE role_permissions (
                                  role_id VARCHAR(36) NOT NULL,
                                  permission_id VARCHAR(36) NOT NULL,
                                  PRIMARY KEY (role_id, permission_id),
                                  CONSTRAINT fk_rp_role FOREIGN KEY (role_id)
                                      REFERENCES roles (id) ON DELETE CASCADE,
                                  CONSTRAINT fk_rp_permission FOREIGN KEY (permission_id)
                                      REFERENCES permissions (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE admin_users (
                             id VARCHAR(36) PRIMARY KEY,
                             username VARCHAR(100) NOT NULL UNIQUE,
                             email VARCHAR(150) NOT NULL UNIQUE,
                             active BOOLEAN NOT NULL DEFAULT TRUE,
                             created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE admin_user_roles (
                                  admin_user_id VARCHAR(36) NOT NULL,
                                  role_id VARCHAR(36) NOT NULL,
                                  PRIMARY KEY (admin_user_id, role_id),
                                  CONSTRAINT fk_aur_admin FOREIGN KEY (admin_user_id)
                                      REFERENCES admin_users (id) ON DELETE CASCADE,
                                  CONSTRAINT fk_aur_role FOREIGN KEY (role_id)
                                      REFERENCES roles (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE audit_logs (
                            id VARCHAR(36) PRIMARY KEY,
                            admin_user_id VARCHAR(36) NOT NULL,
                            action VARCHAR(100) NOT NULL,
                            resource_type VARCHAR(50) NOT NULL,
                            resource_id VARCHAR(64),
                            details TEXT,
                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_audit_admin FOREIGN KEY (admin_user_id)
                                REFERENCES admin_users (id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Datos iniciales para probar rápidamente en Swagger
INSERT INTO permissions (id, name, description) VALUES
                                                    ('perm-1', 'CONTENT_MANAGER', 'Crear y editar títulos del catálogo'),
                                                    ('perm-2', 'CONTENT_APPROVER', 'Aprobar y publicar contenido'),
                                                    ('perm-3', 'ADMIN_MANAGER', 'Gestionar cuentas administrativas y roles');

INSERT INTO roles (id, name, description) VALUES
                                              ('role-1', 'SUPER_ADMIN', 'Acceso total al panel administrativo'),
                                              ('role-2', 'EDITOR', 'Solo gestión de borradores');

INSERT INTO role_permissions (role_id, permission_id) VALUES
                                                          ('role-1', 'perm-1'), ('role-1', 'perm-2'), ('role-1', 'perm-3'),
                                                          ('role-2', 'perm-1');

INSERT INTO admin_users (id, username, email, active) VALUES
    ('admin-1', 'admin_principal', 'admin@platform.com', TRUE);

INSERT INTO admin_user_roles (admin_user_id, role_id) VALUES
    ('admin-1', 'role-1');