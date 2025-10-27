# **SAM \- Microsserviço de Usuários (Disciplina: Sistemas Distribuídos e Mobile)**

Este repositório contém o código-fonte do microsserviço de gerenciamento de usuários para o projeto **SAM (Sistema de Monitoramento de Ambientes)**, desenvolvido como parte da disciplina de Sistemas Distribuídos e Mobile.

## **🎯 Objetivo do Projeto (SAM)**

O **SAM** visa ser uma plataforma cloud-native para monitorar condições ambientais (como temperatura, umidade, etc.) de locais críticos (ex: salas de servidores) em tempo real, utilizando sensores IoT simulados, armazenamento distribuído e visualização via aplicativo mobile e dashboards.

Este microsserviço específico (servico-de-usuarios) é responsável por gerenciar as entidades de Usuário/Administrador da plataforma, oferecendo uma API RESTful para operações CRUD (Create, Read, Update, Delete).

## **✨ Funcionalidades Implementadas**

* **API RESTful** para gerenciamento de Usuários:  
  * POST /usuarios: Cria um novo usuário.  
  * GET /usuarios: Lista todos os usuários.  
  * GET /usuarios/{id}: Busca um usuário pelo seu ID.  
  * GET /usuarios/buscarPorNome?nome=...: Busca usuários por nome.  
  * PUT /usuarios/{id}: Atualiza um usuário existente.  
  * DELETE /usuarios/{id}: Exclui um usuário.  
* Persistência de dados utilizando **AWS DynamoDB**.  
* Testes de integração com **JUnit 4** (validando a camada de persistência).  
* Documentação da API gerada automaticamente com **Swagger UI** (SpringDoc).  
* Aplicação "Dockerizada" para fácil implantação.  
* Implantação na nuvem **AWS ECS** utilizando **Fargate**.

## **🛠️ Tecnologias Utilizadas**

* **Linguagem:** Java 17 (OpenJDK)  
* **Framework:** Spring Boot 3  
* **Gerenciador de Dependências:** Apache Maven  
* **Banco de Dados:** AWS DynamoDB (NoSQL)  
* **Acesso a Dados:** Spring Data DynamoDB, AWS SDK v1 (para compatibilidade com Spring Data DynamoDB 5.1.0)  
* **API:** Spring Web (REST Controllers)  
* **Documentação API:** SpringDoc OpenAPI (Swagger UI)  
* **Testes:** JUnit 4 (com JUnit Vintage Engine), Spring Test  
* **Containerização:** Docker  
* **Nuvem:**  
  * AWS ECR (Elastic Container Registry) \- Armazenamento da imagem Docker  
  * AWS ECS (Elastic Container Service) com Fargate \- Execução do contêiner  
* **Ferramentas:**  
  * VS Code  
  * WSL (Ubuntu)  
  * Postman (Testes manuais e automatizados da API)  
  * Git / GitHub (Controle de versão)

## **⚙️ Arquitetura**

Este microsserviço segue uma arquitetura em camadas:

* **rest (Controller):** Expõe os endpoints HTTP da API RESTful. Recebe as requisições, delega para a camada de negócio e retorna as respostas.  
* **negocio (Service):** Contém a lógica de negócio e regras de validação. Orquestra as chamadas para a camada de persistência.  
* **persistencia (Repository):** Interface que estende CrudRepository (Spring Data DynamoDB) para interagir com o banco de dados DynamoDB.  
* **entidades (Entity):** Classes que representam os dados (ex: Usuario), mapeadas para a tabela do DynamoDB com anotações.  
* **Application.java:** Ponto de entrada da aplicação Spring Boot.  
* **DynamoDBConfig.java:** Configuração da conexão com o DynamoDB, lendo as credenciais de um arquivo externo.

## **🚀 Como Executar**

### **Pré-requisitos**

1. **Java 17+ (JDK):** Instalado e configurado (JAVA\_HOME).  
2. **Apache Maven:** Instalado e configurado.  
3. **AWS CLI:** Instalada e configurada (aws configure) com suas credenciais.  
4. **Docker Engine:** Instalado (via CLI no WSL ou Docker Desktop).  
5. **Arquivo de Credenciais AWS:** Crie um arquivo application.properties no diretório \~/sam-config/ (fora deste projeto) com o seguinte conteúdo (substitua pelas suas chaves):  
   amazon.aws.accesskey=SUA\_ACCESS\_KEY\_ID  
   amazon.aws.secretkey=SUA\_SECRET\_ACCESS\_KEY

6. **Tabela DynamoDB:** Uma tabela chamada usuarios com chave primária id (String) criada na sua conta AWS (na região configurada no DynamoDBConfig.java, ex: us-east-2).

### **Executando Localmente (Via Maven/Spring Boot)**

1. Clone o repositório (se ainda não o fez) e entre na pasta do microsserviço:  
   \# Exemplo:  
   \# git clone https://github.com/seu-usuario/seu-repositorio-sdm.git
   cd sdm/servico-de-usuarios 

   *(Ajuste a URL do clone se necessário)*  
2. Compile o projeto:  
   mvn clean compile

3. Execute a aplicação (passando o local do arquivo de propriedades):  
   mvn spring-boot:run \-Dspring-boot.run.jvmArguments="-Dspring.config.location=file:/home/caiocampolino/sam-config/"

   *(Ajuste o caminho /home/caiocampolino/ se necessário)*  
4. A API estará disponível em http://localhost:8080/sam-api.

### **Executando Localmente (Via Docker)**

1. **Construa a Imagem Docker:**  
   * Gere o JAR primeiro (execute na pasta servico-de-usuarios):  
     mvn clean package \-DskipTests

   * Navegue até a pasta docker dentro do projeto:  
     cd docker

   * Copie o JAR gerado para a pasta docker (verifique o nome exato do JAR na pasta target):  
     cp ../target/servico-de-usuarios-1.0-SNAPSHOT.jar .

   * Construa a imagem (execute na pasta docker):  
     docker build \--build-arg JAR\_FILE=servico-de-usuarios-1.0-SNAPSHOT.jar \-t sam/servico-de-usuarios:1.0 .

2. **Execute o Contêiner Docker:** (Substitua pelas suas chaves reais)  
   docker run \-it \-p 8080:8080 \--rm \--name sam-usuarios \\  
     \-e APP\_AWS\_ACCESSKEY=SUA\_CHAVE\_REAL \\  
     \-e APP\_AWS\_SECRETKEY=SUA\_SECRETA\_REAL \\  
     sam/servico-de-usuarios:1.0

   * Use \--rm para remover o contêiner automaticamente ao parar (com Ctrl+C).  
3. A API estará disponível em http://localhost:8080/sam-api.

## **✅ Como Testar**

Com a aplicação rodando (localmente ou via Docker):

1. **Swagger UI:**  
   * Acesse: http://localhost:8080/sam-api/swagger-ui/index.html  
   * Use a interface gráfica para interagir com os endpoints (POST, GET, PUT, DELETE).  
2. **Postman:**  
   * Configure um Ambiente com a variável host \= http://localhost:8080.  
   * Importe ou crie as requisições para os endpoints /sam-api/usuarios (GET, POST), /sam-api/usuarios/{id} (GET, PUT, DELETE) e /sam-api/usuarios/buscarPorNome.  
   * Execute as requisições e adicione scripts na aba "Tests" para validar os status codes (200, 201, 204, 404).

## **☁️ Implantação na AWS (Resumo)**

1. A imagem Docker é enviada para o **AWS ECR** (Elastic Container Registry) público.  
2. Uma **Task Definition** do tipo Fargate é criada no **AWS ECS** (Elastic Container Service), referenciando a imagem no ECR e configurando recursos (CPU/Memória) e variáveis de ambiente (credenciais AWS).  
3. Um **Cluster** ECS Fargate é utilizado para executar a Task.  
4. Um **Security Group** é configurado para permitir acesso à porta 8080 da Task Fargate a partir de IPs específicos (ex: My IP).  
5. A API fica acessível através do **IP público** atribuído à Task Fargate.

## **👨‍💻 Autor**

* **Caio Campolino**

*Este projeto foi desenvolvido para fins acadêmicos na disciplina de Sistemas Distribuídos e Mobile.*