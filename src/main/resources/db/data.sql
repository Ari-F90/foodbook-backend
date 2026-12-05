

INSERT INTO categorias (nombre) VALUES ('Desayuno'), ('Almuerzo'), ('Comida'), ('Cena'), ('Otros');

INSERT INTO tipos_cocina (nombre) VALUES
 ('Griega'), ('Española'), ('Italiana'), ('Mexicana'), ('Asiática'), ('Libanesa'), ('Otras');


INSERT INTO ingredientes (nombre, basico) VALUES
 ('Patata', FALSE),               -- 1
 ('Huevo', FALSE),                -- 2
 ('Cebolla', FALSE),              -- 3
 ('Aceite de oliva', TRUE),       -- 4
 ('Sal', TRUE),                   -- 5
 ('Pimienta', TRUE),              -- 6
 ('Agua', TRUE),                  -- 7
 ('Berenjena', FALSE),            -- 8
 ('Carne picada', FALSE),         -- 9
 ('Pimiento', FALSE),             -- 10
 ('Ajo', FALSE),                  -- 11
 ('Vino tinto', FALSE),           -- 12
 ('Tomate triturado', FALSE),     -- 13
 ('Canela', FALSE),               -- 14
 ('Pasta', FALSE),                -- 15
 ('Tomate', FALSE),               -- 16
 ('Atún', FALSE),                 -- 17
 ('Maíz', FALSE),                 -- 18
 ('Masa de pizza', FALSE),        -- 19
 ('Mozzarella', FALSE),           -- 20
 ('Albahaca', FALSE),             -- 21
 ('Placas de lasaña', FALSE),     -- 22
 ('Calabacín', FALSE),            -- 23
 ('Zanahoria', FALSE),            -- 24
 ('Bechamel', FALSE),             -- 25
 ('Queso rallado', FALSE),        -- 26
 ('Tortilla de trigo', FALSE),    -- 27
 ('Lechuga', FALSE),              -- 28
 ('Aguacate', FALSE),             -- 29
 ('Salsa de yogur', FALSE),       -- 30
 ('Garbanzos cocidos', FALSE),    -- 31
 ('Tahini', FALSE),               -- 32
 ('Limón', FALSE),                -- 33
 ('Calabaza', FALSE),             -- 34
 ('Puerro', FALSE),               -- 35
 ('Caldo de verduras', FALSE),    -- 36
 ('Quinoa', FALSE),               -- 37
 ('Boniato', FALSE),              -- 38
 ('Espinacas', FALSE),            -- 39
 ('Arroz', FALSE),                -- 40
 ('Pollo', FALSE),                -- 41
 ('Leche', FALSE),                -- 42
 ('Mantequilla', FALSE),          -- 43
 ('Harina', FALSE),               -- 44
 ('Champiñón', FALSE),            -- 45
 ('Nata', FALSE),                 -- 46
 ('Pan', FALSE),                  -- 47
 ('Lentejas', FALSE),             -- 48
 ('Chorizo', FALSE),              -- 49
 ('Gamba', FALSE),                -- 50
 ('Salmón', FALSE),               -- 51
 ('Pepino', FALSE),               -- 52
 ('Perejil', FALSE),              -- 53
 ('Azúcar', FALSE),               -- 54
 ('Vinagre', TRUE),               -- 55
 ('Queso fresco', FALSE),         -- 56
 ('Jamón serrano', FALSE),        -- 57
 ('Pimentón', FALSE);             -- 58

INSERT INTO roles (nombre) VALUES ('USER'), ('ADMIN');

INSERT INTO usuarios (username, email, password) VALUES
 ('admin',          'admin@correo.com',  '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('iker.delgado',   'iker@correo.com',   '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('saul.blanco',    'saul@correo.com',   '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('ari.frias',      'ari@correo.com',    '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('ana.fogones',    'ana@correo.com',    '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('marcos.cocina',  'marcos@correo.com', '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('laura.ollas',    'laura@correo.com',  '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG'),
 ('sofia.tapas',    'sofia@correo.com',  '$2a$10$uisUQhAxVKyTX5QWGxcUDONOKzS1/dZUGi8S3sCg9OR9561m7VBxG');


INSERT INTO usuarios_roles (id_usuario, id_rol) VALUES
 (1, 2),  -- admin          · ADMIN
 (2, 1),  -- iker.delgado   · USER
 (3, 1),  -- saul.blanco    · USER
 (4, 1),  -- ari.frias      · USER
 (5, 1),  -- ana.fogones    · USER
 (6, 1),  -- marcos.cocina  · USER
 (7, 1),  -- laura.ollas    · USER
 (8, 1);  -- sofia.tapas    · USER

INSERT INTO platos (id_usuario, id_categoria, id_tipo_cocina, nombre, descripcion, imagen_url, tiempo_preparacion, elaboracion, estado) VALUES
 (5, 3, 1, 'Musaka', 'Clásico plato griego de berenjenas, carne y bechamel gratinada.', NULL, 60,
  E'Laminar las berenjenas y marcarlas en la plancha.\nPicar pimiento, ajo y cebolla.\nDorar la carne picada.\nMojar con el vino, reducir y añadir el tomate.\nMontar en una fuente capas de patata, berenjena y carne.\nCubrir con bechamel y queso rallado y hornear 30 min a 180 °C.', 'PUBLICADO'),
 (6, 2, 3, 'Ensalada de pasta', 'Fresca y rápida, ideal para llevar.', NULL, 20,
  E'Cocer la pasta y enfriarla con agua fría.\nPicar el tomate.\nMezclar todo y aliñar con aceite y sal.', 'PUBLICADO'),
 (7, 4, 2, 'Tortilla de patatas', 'La de toda la vida, jugosa por dentro.', NULL, 35,
  E'Pelar y cortar las patatas y la cebolla.\nPocharlas en aceite a fuego suave.\nMezclar con los huevos batidos.\nCuajar la tortilla por los dos lados.', 'PUBLICADO'),
 (6, 4, 3, 'Pizza margarita', 'Masa fina con tomate, mozzarella y albahaca.', NULL, 30,
  E'Extender la masa y cubrir con el tomate.\nAñadir la mozzarella en trozos.\nHornear 12 min a 220 °C.\nTerminar con albahaca y un chorro de aceite.', 'OCULTO'),
 (5, 3, 3, 'Lasaña de verduras', 'Capas de pasta, verduras y bechamel.', NULL, 55,
  E'Saltear las verduras picadas y añadir el tomate.\nMontar capas de pasta, relleno y bechamel.\nCubrir con queso y hornear 35 min a 180 °C.', 'PUBLICADO'),
 (7, 5, 7, 'Wrap de verduras', 'Un bocado rápido y ligero.', NULL, 15,
  E'Rallar la zanahoria y cortar la lechuga y el aguacate.\nRepartir en las tortillas con la salsa.\nEnrollar y cortar por la mitad.', 'PUBLICADO'),
 (8, 5, 6, 'Hummus casero', 'Crema de garbanzos con tahini y limón.', NULL, 10,
  E'Triturar los garbanzos con el tahini, el limón y el ajo.\nAñadir aceite y sal hasta tener una crema fina.', 'PUBLICADO'),
 (8, 4, 2, 'Crema de calabaza', 'Suave y reconfortante.', NULL, 40,
  E'Pochar el puerro y añadir la calabaza y la patata en trozos.\nCubrir con el caldo y cocer 25 min.\nTriturar hasta que quede fina.', 'PUBLICADO');


INSERT INTO favoritos (id_usuario, id_plato) VALUES
 (5, 3),  -- ana.fogones      · Tortilla de patatas
 (5, 7),  -- ana.fogones      · Hummus casero
 (6, 1),  -- marcos.cocina    · Musaka
 (7, 1),  -- laura.ollas      · Musaka
 (7, 5);  -- laura.ollas      · Lasaña de verduras

INSERT INTO platos (id_usuario, id_categoria, id_tipo_cocina, nombre, descripcion, imagen_url, tiempo_preparacion, elaboracion, estado) VALUES
 (5, 2, 7, 'Bowl de quinoa', 'Quinoa con verduras asadas y garbanzos.', NULL, 25,
  E'Cocer la quinoa 15 min y escurrir.\nAsar el boniato en dados 20 min a 200 °C.\nMontar el bowl con la quinoa, el boniato, los garbanzos, el aguacate y las espinacas.', 'OCULTO');
-- plato 9: recién creado por ana.fogones, pendiente de que un administrador lo publique


INSERT INTO platos_ingredientes (id_plato, id_ingrediente, cantidad, unidad) VALUES
 -- 1 · Musaka
 (1, 8, 3, 'unidad'),         -- Berenjena
 (1, 9, 500, 'g'),            -- Carne picada
 (1, 1, 2, 'unidad'),         -- Patata
 (1, 3, 1, 'unidad'),         -- Cebolla
 (1, 10, 1, 'unidad'),        -- Pimiento
 (1, 11, 2, 'unidad'),        -- Ajo
 (1, 12, 200, 'ml'),          -- Vino tinto
 (1, 13, 400, 'g'),           -- Tomate triturado
 (1, 5, NULL, 'al gusto'),    -- Sal
 (1, 6, NULL, 'al gusto'),    -- Pimienta
 (1, 14, NULL, 'al gusto'),   -- Canela
 -- 2 · Ensalada de pasta
 (2, 15, 250, 'g'),           -- Pasta
 (2, 16, 1, 'unidad'),        -- Tomate
 (2, 17, 1, 'unidad'),        -- Atún
 (2, 18, 100, 'g'),           -- Maíz
 (2, 4, NULL, 'al gusto'),    -- Aceite de oliva
 (2, 5, NULL, 'al gusto'),    -- Sal
 -- 3 · Tortilla de patatas
 (3, 2, 5, 'unidad'),         -- Huevo
 (3, 1, 4, 'unidad'),         -- Patata
 (3, 3, 1, 'unidad'),         -- Cebolla
 (3, 4, NULL, 'al gusto'),    -- Aceite de oliva
 (3, 5, NULL, 'al gusto'),    -- Sal
 -- 4 · Pizza margarita
 (4, 19, 1, 'unidad'),        -- Masa de pizza
 (4, 13, 200, 'g'),           -- Tomate triturado
 (4, 20, 150, 'g'),           -- Mozzarella
 (4, 21, NULL, 'al gusto'),   -- Albahaca
 (4, 4, NULL, 'al gusto'),    -- Aceite de oliva
 -- 5 · Lasaña de verduras
 (5, 22, 8, 'unidad'),        -- Placas de lasaña
 (5, 23, 1, 'unidad'),        -- Calabacín
 (5, 8, 1, 'unidad'),         -- Berenjena
 (5, 24, 1, 'unidad'),        -- Zanahoria
 (5, 13, 400, 'g'),           -- Tomate triturado
 (5, 25, 500, 'ml'),          -- Bechamel
 (5, 26, 100, 'g'),           -- Queso rallado
 -- 6 · Wrap de verduras
 (6, 27, 2, 'unidad'),        -- Tortilla de trigo
 (6, 24, 1, 'unidad'),        -- Zanahoria
 (6, 28, NULL, 'al gusto'),   -- Lechuga
 (6, 29, 1, 'unidad'),        -- Aguacate
 (6, 30, NULL, 'al gusto'),   -- Salsa de yogur
 -- 7 · Hummus casero
 (7, 31, 400, 'g'),           -- Garbanzos cocidos
 (7, 32, 2, 'cucharada'),     -- Tahini
 (7, 33, 1, 'unidad'),        -- Limón
 (7, 11, 1, 'unidad'),        -- Ajo
 (7, 4, NULL, 'al gusto'),    -- Aceite de oliva
 (7, 5, NULL, 'al gusto'),    -- Sal
 -- 8 · Crema de calabaza
 (8, 34, 600, 'g'),           -- Calabaza
 (8, 35, 1, 'unidad'),        -- Puerro
 (8, 1, 1, 'unidad'),         -- Patata
 (8, 36, 500, 'ml'),          -- Caldo de verduras
 (8, 4, NULL, 'al gusto'),    -- Aceite de oliva
 (8, 5, NULL, 'al gusto'),    -- Sal
 -- 9 · Bowl de quinoa
 (9, 37, 200, 'g'),           -- Quinoa
 (9, 38, 1, 'unidad'),        -- Boniato
 (9, 31, 200, 'g'),           -- Garbanzos cocidos
 (9, 29, 1, 'unidad'),        -- Aguacate
 (9, 39, NULL, 'al gusto'),   -- Espinacas
 (9, 4, NULL, 'al gusto'),    -- Aceite de oliva
 (9, 5, NULL, 'al gusto');    -- Sal


INSERT INTO favoritos (id_usuario, id_plato) VALUES (5, 8), (5, 2);


INSERT INTO comentarios (id_usuario, id_plato, valoracion, texto) VALUES
 (7, 1, 5, 'Me ha salido buenísima. La canela marca la diferencia.'),
 (6, 1, 4, 'Muy rica, aunque tarda un poco más de una hora.'),
 (8, 1, 5, 'La hice para una cena con amigos y repitieron.'),
 (2, 1, 4, 'Una receta fácil y muy rica. La repetiré el domingo.'),
 (5, 3, 5, 'La de toda la vida. Con la cebolla pochada queda jugosa.'),
 (8, 3, 4, 'Muy buena. Yo le puse un poco menos de aceite.'),
 (3, 5, 4, 'Ideal para aprovechar verduras. Repetiré.'),
 (3, 7, 5, 'Rápido y barato. Con pimentón queda genial.'),
 (4, 2, 3, 'Está bien, pero le faltaba algo de aliño.');


INSERT INTO menus (id_usuario, nombre, fecha_inicio) VALUES (5, 'Semana 23-29 nov', '2026-11-23');

INSERT INTO menus_platos (id_menu, dia, momento, id_plato) VALUES
 (1, 1, 'COMIDA', 5),   -- lunes comida:  Lasaña de verduras (de ana)
 (1, 1, 'CENA',   3),   -- lunes cena:    Tortilla de patatas (de laura.ollas)
 (1, 2, 'COMIDA', 2),   -- martes comida: Ensalada de pasta (de marcos.cocina)
 (1, 2, 'CENA',   8);   -- martes cena:   Crema de calabaza (de sofia.tapas)