#!/bin/bash

echo "=> Executando app.sh (Script de Inicialização do Container)"

# Verifica se as variáveis de ambiente essenciais foram passadas
if [ -z "${APP_AWS_ACCESSKEY}" ] || [ -z "${APP_AWS_SECRETKEY}" ]; then
  echo "[ERRO] As variáveis de ambiente APP_AWS_ACCESSKEY e APP_AWS_SECRETKEY devem ser definidas ao executar 'docker run'!"
  echo "Exemplo: docker run -e APP_AWS_ACCESSKEY=SUA_CHAVE -e APP_AWS_SECRETKEY=SEU_SEGREDO ..."
  exit 1 # Termina o script com erro
fi

echo "=> Substituindo placeholders de credenciais em application.properties"

# Usa 'sed' para substituir os placeholders no arquivo.
sed -i "s#APP_AWS_ACCESSKEY#${APP_AWS_ACCESSKEY}#g" application.properties
sed -i "s#APP_AWS_SECRETKEY#${APP_AWS_SECRETKEY}#g" application.properties

echo "=> application.properties configurado com as credenciais fornecidas."

echo "=> Iniciando a aplicação Spring Boot (app.jar)..."
# Executa o comando Java para iniciar a aplicação Spring Boot
java -jar app.jar
