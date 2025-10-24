package br.com.sam.persistencia;

import org.socialsignin.spring.data.dynamodb.repository.config.EnableDynamoDBRepositories;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClient;
import com.amazonaws.regions.Region; // <-- IMPORT CORRETO (SINGULAR)
import com.amazonaws.regions.Regions;

@Configuration
@EnableDynamoDBRepositories(basePackages = "br.com.sam.persistencia") // Diz onde estão os Repositories
public class DynamoDBConfig {

    // Pega os valores do arquivo application.properties
    @Value("${amazon.aws.accesskey}")
    private String amazonAWSAccessKey;

    @Value("${amazon.aws.secretkey}")
    private String amazonAWSSecretKey;

    @Bean
    public AmazonDynamoDB amazonDynamoDB() {
        // Cria o cliente do DynamoDB com as credenciais
        AWSCredentials credentials = new BasicAWSCredentials(amazonAWSAccessKey, amazonAWSSecretKey);
        AmazonDynamoDB amazonDynamoDB = new AmazonDynamoDBClient(credentials);
        
        // ** LINHA CORRIGIDA **
        // Precisamos converter o enum 'Regions' para um objeto 'Region'
        amazonDynamoDB.setRegion(Region.getRegion(Regions.US_EAST_2)); 

        return amazonDynamoDB;
    }
}