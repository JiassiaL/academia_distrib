package com.uniminuto.academia_distrib.infrastructure.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;


@Configuration
public class DataSourceAcademicaConfig {
@Bean
    public DataSource dsMaster() {
        return createDS(5433, "master");
    }

    @Bean
    public DataSource dsSlave1() {
        return createDS(5434, "slave_1");
    }

    @Bean
    public DataSource dsSlave2() {
        return createDS(5435, "slave_2");
    }

    private DataSource createDS(int port, String dbName) {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("org.postgresql.Driver");
        ds.setUrl("jdbc:postgresql://localhost:" + port + "/" + dbName);
        ds.setUsername("postgres"); 
        ds.setPassword("postgres"); // Verifica que este sea tu password real
        return ds;
    }
}