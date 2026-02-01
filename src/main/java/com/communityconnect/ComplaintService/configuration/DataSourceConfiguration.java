package com.communityconnect.ComplaintService.configuration;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration

public class DataSourceConfiguration {

    @PostConstruct
    public void printEnv() {
        System.out.println("ENV CHECK: " + System.getenv("COMMUNITY_CONNECT_COMPLAINT_SERVICE_URL"));
    }
    
    @Value("${COMMUNITY_CONNECT_USER_DATABASE_USERNAME}")
    String userName;

    @Value("${COMMUNITY_CONNECT_USER_DATABASE_PASSWORD}")
    String password;

    @Value("${COMMUNITY_CONNECT_COMPLAINT_SERVICE_URL}")
    String jdbcUrl;



    @Bean
    @Profile("dev")
    public DataSource devDataSource()
    {
        System.out.println("JDBC URL: " + jdbcUrl);
        System.out.println("Username: " + userName);
        HikariDataSource dataSource=new HikariDataSource();
        dataSource.setJdbcUrl(jdbcUrl);
        dataSource.setUsername(userName);
        dataSource.setPassword(password);
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        return dataSource;
    }
}
