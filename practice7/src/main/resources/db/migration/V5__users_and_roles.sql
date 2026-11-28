CREATE TABLE roles (
                       id   BIGSERIAL PRIMARY KEY,
                       name VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE users (
                       id       BIGSERIAL PRIMARY KEY,
                       username VARCHAR(50)  NOT NULL UNIQUE,
                       password VARCHAR(100) NOT NULL,
                       enabled  BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE user_roles (
                            user_id BIGINT NOT NULL REFERENCES users(id),
                            role_id BIGINT NOT NULL REFERENCES roles(id),
                            PRIMARY KEY (user_id, role_id)
);

INSERT INTO roles (name) VALUES ('STUDENT'), ('ADMIN');

INSERT INTO users (username, password) VALUES
                                           ('student', '$2b$10$8kQ2/lP4kSAUpcMDOXfFZOTdViUkfEoyGROULWxipkleXvtpTHInS'),
                                           ('admin',   '$2b$10$BdeNOgjYEmp8Hpgap.gmVumwqlLpWeX.zwWEDdkiUdepBiH2oZmCy');

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r
WHERE (u.username = 'student' AND r.name = 'STUDENT')
   OR (u.username = 'admin'   AND r.name = 'ADMIN');