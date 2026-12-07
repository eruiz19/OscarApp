
-- Usuários iniciais para testes do OscarApp
-- Senha de todos os usuários: ender123
-- As senhas estão armazenadas utilizando BCrypt

INSERT INTO usuario (login, senha) VALUES
    ('usuario1', '$2a$10$/u/zSc2yDxEi/75HHUak2uHQfRFIBs7ofwibqRszwJwSRyI3oo6NG'),
    ('usuario2', '$2a$10$yJnklMlVggAmw0bhduxyNeVdrYPP0D..g.PIQkxzK4gmRmbQH6ozu'),
    ('usuario3', '$2a$10$ldvE0QPT9/b/LJt50E2Wp.QIRpBgGyDVFQr8lt4G9D1rlm.MZIONe'),
    ('usuario4', '$2a$10$yrS4.ap7WVD3CXSfdgQU6eDJAfCbY7B5BD1iUb95qnjKmPmNaFhgC'),
    ('usuario5', '$2a$10$4UjdTW7EluL.y6Y/Wi/fOe/lVj57iu/K2xMAxDKmpM7lXQlgWzxh.')
ON CONFLICT (LOGIN) DO NOTHING;