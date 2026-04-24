# Checkpoint-2-de-DevOps-Cloud-Computing

**Descrição da Infraestrutura e Implementação**

Neste Checkpoint, foi criado uma instância Ubuntu 20.04 na Oracle Cloud Infrastructure (OCI), utilizando os recursos do nível Always Free. A infraestrutura foi configurada para suportar uma arquitetura de microsserviços conteinerizada.

**Principais características do projeto**

Instância configurada com regras de ingresso (Ingress Rules) no Security List da OCI e da Azure, permitindo tráfego externo via protocolo TCP na porta 8080.

É realizado a utilização do Docker para isolamento e execução dos serviços.

Persistência de Dados é realizada por um container dedicado com MySQL 8.0, configurado em uma rede virtual interna do Docker para comunicação segura com a aplicação.

Aplicação Backend Web API desenvolvida em Java/Spring Boot, conteinerizada e conectada ao banco de dados, realizando o seed automático de dados fictícios de produtos (ID, nome, quantidade e preço).

A aplicação está disponível publicamente através do IP da instância na porta 8080.

Link da VM Oracle: http://137.131.168.119:8080/produtos
Link da VM Azure: http://102.37.147.237:8080/produtos