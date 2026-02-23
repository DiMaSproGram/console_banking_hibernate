package org.example.config;

import org.example.dto.Account;
import org.example.dto.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class HibernateConfig {

    @Autowired
    private Environment env;

    @Bean
    public SessionFactory sessionFactory() {
        org.hibernate.cfg.Configuration configuration = new org.hibernate.cfg.Configuration();

        configuration.addPackage("org.example.model")
                .setProperty("hibernate.connection.driver.class", env.getProperty("hibernate.connection.driver.class"))
                .setProperty("hibernate.connection.url", env.getProperty("hibernate.connection.urls"))
                .setProperty("hibernate.connection.username", env.getProperty("hibernate.connection.username"))
                .setProperty("hibernate.connection.password", env.getProperty("hibernate.connection.password"))
                .setProperty("hibernate.show_sql", env.getProperty("hibernate.show_sql"))
                .setProperty("hibernate.hbm2ddl.auto", env.getProperty("hibernate.hbm2ddl.auto"))
                .setProperty("hibernate.current_session_context_class", env.getProperty("hibernate.current_session_context_class"));

        configuration.addAnnotatedClass(User.class);
        configuration.addAnnotatedClass(Account.class);

        return configuration.buildSessionFactory();
    }
}
