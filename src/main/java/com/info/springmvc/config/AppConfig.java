package com.info.springmvc.config;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@ComponentScan(basePackages = {"com.info.springmvc.serviceimpl", "com.info.springmvc.service","com.info.springmvc.dao","com.info.springmvc.daoimpl", "com.info.springmvc.controller"})
@EnableMongoRepositories(basePackages = {"com.info.springmvc.dao","com.info.springmvc.daoimpl"})
public class AppConfig {

    @Bean
    public MongoClient mongoClient() {
        return MongoClients.create("mongodb://localhost:27017/accountWallet");
    }

    @Bean
    public MongoTemplate mongoTemplate() {
        return new MongoTemplate(mongoClient(), "accountWallet"); // database name
    }
}