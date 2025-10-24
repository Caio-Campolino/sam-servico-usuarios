# Usar uma imagem base oficial do OpenJDK 17 (compatível com Java 17 do projeto)
FROM openjdk:17-jdk-slim

# Definir as variáveis de ambiente que o 'docker run' irá fornecer
ENV APP_AWS_ACCESSKEY=""
ENV APP_AWS_SECRETKEY=""

# Definir o diretório de trabalho dentro do container
WORKDIR /usr/src/app

# Argumento para receber o nome do JAR durante o build
ARG JAR_FILE=servico-de-usuarios-1.0-SNAPSHOT.jar # Define um valor padrão

# Copiar o JAR do host para dentro da imagem com o nome 'app.jar'
COPY ${JAR_FILE} app.jar

# Copiar o script de inicialização e o application.properties para dentro da imagem
COPY app.sh app.sh
COPY application.properties application.properties

# Instala dos2unix (se necessário), ajusta o formato do script e dá permissão de execução
# RUN apt-get update && apt-get install -y dos2unix && rm -rf /var/lib/apt/lists/*
# RUN dos2unix app.sh && chmod +x app.sh
# Se você criou/editou o app.sh no Linux/WSL, apenas o chmod é necessário:
RUN chmod +x app.sh

# Expor a porta 8080 que a aplicação Spring Boot usa
EXPOSE 8080

# Comando que será executado quando o container iniciar
ENTRYPOINT ["/bin/bash", "/usr/src/app/app.sh"]
