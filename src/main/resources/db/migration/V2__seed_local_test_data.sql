INSERT INTO users (id, nombre, email, fecha_registro)
VALUES
    (1, 'Ana Gomez', 'ana.gomez@example.com', CURRENT_TIMESTAMP),
    (2, 'Luis Perez', 'luis.perez@example.com', CURRENT_TIMESTAMP)
ON CONFLICT (id) DO NOTHING;

INSERT INTO authors (id, nombre, fecha_nacimiento)
VALUES
    (1, 'Gabriel Garcia Marquez', DATE '1927-03-06'),
    (2, 'Isabel Allende', DATE '1942-08-02'),
    (3, 'Jorge Luis Borges', DATE '1899-08-24')
ON CONFLICT (id) DO NOTHING;

INSERT INTO books (id, titulo, anio_publicacion, autor_id, usuario_prestado_id)
VALUES
    (1, 'Cien anos de soledad', 1967, 1, NULL),
    (2, 'El amor en los tiempos del colera', 1985, 1, 1),
    (3, 'La casa de los espiritus', 1982, 2, NULL),
    (4, 'Ficciones', 1944, 3, 2)
ON CONFLICT (id) DO NOTHING;

SELECT setval(pg_get_serial_sequence('users', 'id'), (SELECT max(id) FROM users));
SELECT setval(pg_get_serial_sequence('authors', 'id'), (SELECT max(id) FROM authors));
SELECT setval(pg_get_serial_sequence('books', 'id'), (SELECT max(id) FROM books));
