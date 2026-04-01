CREATE TABLE itempedido(
   id BIGINT not null auto_increment,
   item VARCHAR(30) not null,
   valorUnitario DECIMAL(8,2) not null,
   quantidade int not null,
   id_pedido BIGINT not null,
   CONSTRAINT FOREIGN KEY (id_pedido) REFERENCES pedido(id),
   PRIMARY KEY(id)
)engine=InnoDB default charset=utf8;