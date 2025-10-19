alter table medicos
add telefone varchar(20) default '(00) 000000000' not null;

alter table medicos
alter column telefone drop default;