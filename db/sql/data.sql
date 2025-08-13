-- Insertar usuarios (antes clientes)
INSERT INTO usuarios (nombre, apellido, email, telefono, password, estado, tipo)
VALUES
('Juan', 'Perez', 'juan.perez@example.com', '3001234567', '$2a$10$bmTsrrofgZYkCvLJLj1KLe385NXwvzaEOjduhWN0GuVPQzzFWJvzO', 'activo', 'cliente'),
('Maria', 'Gomez', 'maria.gomez@example.com', '3012345678', '$2a$10$bmTsrrofgZYkCvLJLj1KLe385NXwvzaEOjduhWN0GuVPQzzFWJvzO', 'activo', 'cliente'),
('Luis', 'Martinez', 'luis.martinez@example.com', '3023456789', '$2a$10$bmTsrrofgZYkCvLJLj1KLe385NXwvzaEOjduhWN0GuVPQzzFWJvzO', 'inhabilitado', 'cliente');

-- Insertar películas (sin cambios)
INSERT INTO peliculas (titulo, descripcion, imagen_url, estado, fecha_estreno, duracion, genero, precio)
VALUES
('Bastardos sin gloria', 'Durante la Segunda Guerra Mundial, un grupo de soldados judíos estadounidenses tiene la misión de acabar con líderes nazis.', 'peliculas/bastardos.jpg', 'activa', '2009-08-20', 153, 'Guerra', 15.00),
('Interestelar', 'Un grupo de exploradores viaja a través de un agujero de gusano en el espacio para salvar a la humanidad.', 'peliculas/interestelar.jpg', 'activa', '2014-11-07', 169, 'Ciencia Ficción', 15.00),
('El Señor de los Anillos: La Comunidad del Anillo', 'Un hobbit y sus amigos emprenden una misión para destruir un anillo poderoso.', 'peliculas/senor_anillos.jpeg', 'activa', '2001-12-19', 178, 'Fantasía', 15.00),
('Pulp Fiction', 'Historias entrelazadas de crimen en Los Ángeles, con giros inesperados.', 'peliculas/pulp.jpeg', 'activa', '1994-10-14', 154, 'Crimen', 15.00),
('El Rey León', 'La historia de Simba, un joven león que debe reclamar su trono.', 'peliculas/reyleon.jpeg', 'activa', '1994-06-15', 88, 'Animación', 15.00),
('Gladiador', 'Un general romano es traicionado y busca venganza en la arena.', 'peliculas/gladiador.jpg', 'activa', '2000-05-05', 155, 'Acción', 15.00),
('Avatar', 'Un ex marine se infiltra en una tribu alienígena para ayudar a los humanos a extraer recursos.', 'peliculas/avatar.jpg', 'activa', '2009-12-18', 162, 'Ciencia Ficción', 15.00),
('El Padrino', 'La historia de la familia Corleone y su imperio criminal.', 'peliculas/padrino.jpg', 'activa', '1972-03-24', 175, 'Drama', 15.00),
('Fight Club', 'Un oficinista insomne y un vendedor de jabón crean un club de lucha.', 'peliculas/club.jpg', 'activa', '1999-10-15', 139, 'Drama', 15.00);
('Forrest Gump', 'La vida de Forrest Gump, un hombre con un coeficiente intelectual bajo, que vive momentos históricos.', 'peliculas/forrest.jpg', 'activa', '1994-07-06', 142, 'Drama', 15.00);

-- Insertar compras (cambio id_cliente a id_usuario)
INSERT INTO compras (id_usuario, total, metodo_pago)
VALUES
(1, 45.00, 'tarjeta'),
(2, 30.00, 'efectivo'),
(1, 60.00, 'transferencia');

-- Insertar entradas (sin cambios)
INSERT INTO entradas (id_compra, id_pelicula, silla, precio_unitario)
VALUES
(1, 1, 'A01', 15.00),  -- Juan compra 1 silla para Bastardos sin gloria
(1, 1, 'A02', 15.00),  -- Juan compra otra silla para la misma peli
(1, 2, 'B01', 15.00),  -- Juan compra 1 silla para Pulp Fiction
(2, 3, 'C01', 15.00),  -- María compr
