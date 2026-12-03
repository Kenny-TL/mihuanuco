insert into lugares (nombre, categoria, ubicacion, descripcion, imagen, hora_apertura, hora_cierre) values
('Kotosh', 'Cultural', 'Huánuco',
 'Complejo arqueológico conocido por el Templo de las Manos Cruzadas.',
 'kotosh', 8, 17),
('Plaza de Armas de Huánuco', 'Cultural', 'Centro de Huánuco',
 'Espacio público representativo de la ciudad de Huánuco.',
 'plaza_huanuco', 0, 24),
('Cueva de las Lechuzas', 'Natural', 'Tingo María',
 'Atractivo natural ubicado en el Parque Nacional Tingo María.',
 'cueva_lechuzas', 8, 18),
('Bella Durmiente', 'Natural', 'Tingo María',
 'Formación montañosa reconocida por su silueta característica.',
 'bella_durmiente', 0, 24),
('Tomayquichua', 'Cultural', 'Ambo, Huánuco',
 'Localidad tradicional conocida por su historia y atractivos culturales.',
 'tomayquichua', 8, 12);

insert into resenas (lugar_id, autor, calificacion, comentario)
select id, 'María', 5, 'Un lugar lleno de historia, muy bien cuidado.'
from lugares where nombre = 'Kotosh';

insert into resenas (lugar_id, autor, calificacion, comentario)
select id, 'Carlos', 4, 'Vale la pena la visita, mejor ir temprano.'
from lugares where nombre = 'Kotosh';

insert into resenas (lugar_id, autor, calificacion, comentario)
select id, 'Lucía', 4, 'Ideal para pasear en la tarde.'
from lugares where nombre = 'Plaza de Armas de Huánuco';

insert into resenas (lugar_id, autor, calificacion, comentario)
select id, 'Diego', 3, 'Bonita, pero a veces hay mucha gente.'
from lugares where nombre = 'Plaza de Armas de Huánuco';

insert into resenas (lugar_id, autor, calificacion, comentario)
select id, 'Ana', 5, 'Impresionante, hay que ir con guía.'
from lugares where nombre = 'Cueva de las Lechuzas';

insert into resenas (lugar_id, autor, calificacion, comentario)
select id, 'Jorge', 5, 'Las vistas son increíbles.'
from lugares where nombre = 'Bella Durmiente';