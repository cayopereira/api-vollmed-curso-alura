alter table medicos
add column ativo smallint;

update medicos set ativo = 1;

ALTER TABLE medicos
ALTER COLUMN ativo SET DEFAULT 1;



alter table pacientes
add column ativo smallint;

update pacientes set ativo = 1;

ALTER TABLE pacientes
ALTER COLUMN ativo SET DEFAULT 1;