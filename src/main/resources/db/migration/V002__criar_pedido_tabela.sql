CREATE TABLE pedido(
   id BIGINT not null auto_increment,
   valorTotal DECIMAL(10,2) not null,
   dataPedido TIMESTAMP not null,
   cpf_cliente VARCHAR(14) not null,
   CONSTRAINT FOREIGN KEY (cpf_cliente) REFERENCES cliente(cpf),
   PRIMARY KEY(id)
)engine=InnoDB default charset=utf8;

