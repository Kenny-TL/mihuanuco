create table lugares (
  id bigint generated always as identity primary key,
  nombre text not null unique,
  categoria text not null,
  ubicacion text not null,
  descripcion text not null,
  imagen text,
  hora_apertura int not null default 0,
  hora_cierre int not null default 24
);

create table resenas (
  id bigint generated always as identity primary key,
  lugar_id bigint not null references lugares(id) on delete cascade,
  autor text not null,
  calificacion int not null check (calificacion between 1 and 5),
  comentario text not null,
  creado_en timestamptz not null default now()
);

create table propuestas (
  id bigint generated always as identity primary key,
  nombre text not null,
  ubicacion text not null,
  descripcion text not null,
  categoria text not null check (categoria in ('Cultural', 'Natural', 'Gastronómica')),
  acceso text not null check (acceso in ('Libre', 'Pagado')),
  tiene_fotos boolean not null default false,
  estado text not null default 'Pendiente'
    check (estado in ('Pendiente', 'Aprobada', 'Rechazada')),
  creado_en timestamptz not null default now()
);

alter table lugares enable row level security;
alter table resenas enable row level security;
alter table propuestas enable row level security;

create policy "lugares_lectura" on lugares for select using (true);
create policy "resenas_lectura" on resenas for select using (true);

create policy "propuestas_lectura" on propuestas for select using (true);
create policy "propuestas_crear" on propuestas for insert with check (true);
create policy "propuestas_editar" on propuestas for update
  using (estado = 'Pendiente') with check (estado = 'Pendiente');
create policy "propuestas_eliminar" on propuestas for delete
  using (estado = 'Pendiente');