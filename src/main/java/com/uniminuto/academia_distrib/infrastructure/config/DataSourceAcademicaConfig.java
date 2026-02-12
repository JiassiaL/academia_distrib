package com.uniminuto.academia_distrib.infrastructure.config;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import com.atomikos.jdbc.AtomikosDataSourceBean;

@Configuration
@EnableJpaRepositories(
    basePackages = "com.uniminuto.academia_distrib.infrastructure.adapter.academic.repository", // Paquete de este nodo
    entityManagerFactoryRef = "academicaEntityManager",
    transactionManagerRef = "transactionManager" // El único gestor JTA
)
public class DataSourceAcademicaConfig {
    @Bean
    public DataSource dsAcademica
    () {
        // Configura y devuelve el DataSource para la base de datos de talento
        // Aquí puedes usar HikariDataSource, BasicDataSource, etc., según tus necesidades
        // Asegúrate de configurar las propiedades de conexión adecuadamente
        AtomikosDataSourceBean ds = new AtomikosDataSourceBean();
        ds.setUniqueResourceName("xaAcademica");
        ds.setXaDataSourceClassName("org.postgresql.xa.PGXADataSource");
        Properties props = new Properties();
        props.setProperty("user", "postgres");
        props.setProperty("password", "postgres");
        props.setProperty("url", "jdbc:postgresql://localhost:5433/academia");
        ds.setXaProperties(props);
        return ds; // Devuelve la instancia real del DataSource
    }

@Bean
    public LocalContainerEntityManagerFactoryBean academicaEntityManager() {
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setJpaVendorAdapter(vendorAdapter);
        factory.setPackagesToScan("com.uniminuto.academia_distrib.infrastructure.adapter.academic.entity"); // Entidades de este nodo
        factory.setDataSource(dsAcademica());
        factory.setPersistenceUnitName("academicaPersistenceUnit");
        
        // Importante: Indicar a Hibernate que use JTA
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.transaction.jta.platform", "com.atomikos.icatch.jta.hibernate6.AtomikosJtaPlatform");
        properties.put("javax.persistence.transactionType", "JTA");
        factory.setJpaPropertyMap(properties);
        
        return factory;
    }
}
