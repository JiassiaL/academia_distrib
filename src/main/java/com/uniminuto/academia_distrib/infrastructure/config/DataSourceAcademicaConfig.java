package com.uniminuto.academia_distrib.infrastructure.config;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import com.atomikos.jdbc.AtomikosDataSourceBean;

@Configuration
@EnableJpaRepositories(
    basePackages = "com.uniminuto.academia_distrib.infrastructure.adapter.academic.repository",
    entityManagerFactoryRef = "academicaEntityManager",
    transactionManagerRef = "transactionManager"
)
public class DataSourceAcademicaConfig {
    
    @Primary
    @Bean(name = "academicaDataSource")
    public DataSource academicaDataSource() {
        AtomikosDataSourceBean ds = new AtomikosDataSourceBean();
        ds.setUniqueResourceName("xaAcademica");
        ds.setXaDataSourceClassName("org.postgresql.xa.PGXADataSource");
        
        Properties props = new Properties();
        props.setProperty("user", "postgres");
        props.setProperty("password", "postgres");
        props.setProperty("url", "jdbc:postgresql://localhost:5433/academia");
        ds.setXaProperties(props);
        
        ds.setMaxPoolSize(10);
        ds.setBorrowConnectionTimeout(60);
        ds.setTestQuery("SELECT 1");
        
        return ds;
    }

    @Primary
    @Bean(name = "academicaEntityManager")
    public LocalContainerEntityManagerFactoryBean academicaEntityManager(
            @Qualifier("academicaDataSource") DataSource dataSource) {
        
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setGenerateDdl(true);
        vendorAdapter.setShowSql(true);
        
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setJpaVendorAdapter(vendorAdapter);
        factory.setPackagesToScan("com.uniminuto.academia_distrib.infrastructure.adapter.academic.entity");
        factory.setDataSource(dataSource);
        factory.setPersistenceUnitName("academicaPersistenceUnit");
        
        // CAMBIO CRÍTICO: javax.persistence → jakarta.persistence
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.transaction.jta.platform", "com.atomikos.icatch.jta.hibernate6.AtomikosJtaPlatform");
        properties.put("jakarta.persistence.transactionType", "JTA");
        properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.show_sql", "true");
        properties.put("hibernate.format_sql", "true");
        properties.put("hibernate.connection.handling_mode", "DELAYED_ACQUISITION_AND_RELEASE_AFTER_TRANSACTION");
        properties.put("hibernate.jta.allowTransactionAccess", "true");
        
        factory.setJpaPropertyMap(properties);
        return factory;
    }
}