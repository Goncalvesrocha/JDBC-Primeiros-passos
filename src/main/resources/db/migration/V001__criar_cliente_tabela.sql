CREATE TABLE cliente(
      cpf VARCHAR(14) not null,
      nome VARCHAR(50) not null,
      telefone VARCHAR(11) not null,
      email VARCHAR(40) not null,
      PRIMARY KEY(cpf)
)engine=InnoDB default charset=utf8;