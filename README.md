# Checkpoint-2-de-DevOps-Cloud-Computing

**Descrição da Infraestrutura e Implementação**

Neste Checkpoint, foi criado uma instância Ubuntu 20.04 na Oracle Cloud Infrastructure (OCI), utilizando os recursos do nível Always Free. A infraestrutura foi configurada para suportar uma arquitetura de microsserviços conteinerizada.

**Verifique se sua VM ou máquina local já possui o Docker instalado**

docker --version

**Caso nada retornar faça o comando**

sudo apt update && sudo apt install docker.io -y

Após isso podemos começar o processo para se recriar a API em sua própria máquina.

**Crie uma rede**

docker network create fiap_network

**Build da imagem**

docker run --name mysql-db \

--network fiap_network \

-e MYSQL_DATABASE=db_check \

-e MYSQL_USER=user_app \

-e MYSQL_PASSWORD=@Fiap2tds2026 \

-e MYSQL_ROOT_PASSWORD=UmaSenhaMuitoForte123! \

-d mysql:8.0

**Suba o MySQL**

docker build -t cp2_projeto .



**Rode o container**

docker run --name cp2_projeto \

--network fiap_network \

-p 8080:8080 \

-d cp2_projeto

(Se por algum acaso o Firewall ainda lhe bloquear lembre-se de liberar essa porta)



sudo ufw allow 8080/tcp

**Principais características do projeto**

Instância configurada com regras de ingresso (Ingress Rules) no Security List da OCI e da Azure, permitindo tráfego externo via protocolo TCP na porta 8080.

É realizado a utilização do Docker para isolamento e execução dos serviços.

Persistência de Dados é realizada por um container dedicado com MySQL 8.0, configurado em uma rede virtual interna do Docker para comunicação segura com a aplicação.

Aplicação Backend Web API desenvolvida em Java/Spring Boot, conteinerizada e conectada ao banco de dados, realizando o seed automático de dados fictícios de produtos (ID, nome, quantidade e preço).

A aplicação está disponível publicamente através do IP da instância na porta 8080.

Link da VM Oracle: http://137.131.168.119:8080/produtos
Link da VM Azure: http://102.37.147.237:8080/produtos
