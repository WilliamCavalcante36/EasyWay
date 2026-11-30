INSERT INTO pontos_mapa(nome,tipo,x,y,latitude,longitude) VALUES
('Entrada demonstrativa A','ENTRADA',0,0,-15.8,-47.9),('Cruzamento A','CRUZAMENTO',50,0,NULL,NULL),('Cruzamento B','CRUZAMENTO',50,50,NULL,NULL),
('Acesso eletronicos','ACESSO',100,0,NULL,NULL),('Acesso roupas','ACESSO',100,50,NULL,NULL),('Acesso calcados','ACESSO',50,100,NULL,NULL),
('Acesso brinquedos','ACESSO',0,50,NULL,NULL),('Entrada demonstrativa B','ENTRADA',0,100,-15.801,-47.9),('Acesso alimentacao','ACESSO',100,100,NULL,NULL);
INSERT INTO conexoes(origem_id,destino_id,distancia_metros,bidirecional) VALUES (1,2,50,TRUE),(2,3,50,TRUE),(2,4,50,TRUE),(3,5,50,TRUE),(3,6,50,TRUE),(3,7,50,TRUE),(7,8,50,TRUE),(6,9,50,TRUE),(1,4,200,TRUE);
INSERT INTO barracas(nome,descricao,latitude,longitude,ponto_mapa_id) VALUES
('Tech Demo','Eletronicos de demonstracao',-15.8,-47.9,4),('Moda Demo','Roupas de demonstracao',-15.8,-47.9,5),('Passo Demo','Calcados de demonstracao',-15.8,-47.9,6),('Brinca Demo','Brinquedos de demonstracao',-15.8,-47.9,7),('Sabor Demo','Alimentos de demonstracao',-15.8,-47.9,9);
INSERT INTO produtos(nome,descricao,preco) VALUES ('Fone de ouvido','Exemplo',30),('Cabo USB','Exemplo',15),('Camiseta','Exemplo',40),('Calca','Exemplo',70),('Tenis','Exemplo',100),('Chinelo','Exemplo',20),('Boneca','Exemplo',35),('Carrinho','Exemplo',15),('Suco','Exemplo',8),('Salgado','Exemplo',7);
INSERT INTO barracas_produtos(barraca_id,produto_id) VALUES (1,1),(1,2),(2,3),(2,4),(3,5),(3,6),(4,7),(4,8),(5,9),(5,10);
INSERT INTO categorias(nome,descricao) VALUES ('Eletronicos','Exemplo'),('Moda','Exemplo'),('Alimentacao','Exemplo');
INSERT INTO barracas_categorias(barracas_id,categoria_id) VALUES (1,1),(2,2),(3,2),(5,3);
