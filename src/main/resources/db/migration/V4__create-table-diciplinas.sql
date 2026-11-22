create table disciplinas(
    id bigint not null auto_increment,
    nome varchar(255) not null,
    carga_horaria int(11) not null,
    professor_id bigint not null,
    primary key(id),
    foreign key (professor_id) references professores(id)
);