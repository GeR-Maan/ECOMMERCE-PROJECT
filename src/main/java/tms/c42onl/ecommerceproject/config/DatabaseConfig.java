package tms.c42onl.ecommerceproject.config;

import org.apache.tomcat.dbcp.dbcp2.BasicDataSource;
import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

//Конфигурация слоя доступа к данным: пул соединений, Flyway, Hibernate и транзакции.
@Configuration
@ComponentScan(basePackages = "tms.c42onl.ecommerceproject")
@EnableTransactionManagement
public class DatabaseConfig {

    //Пул соединений PostgreSQL. Параметры берутся из VM options или переменных окружения
    @Bean
    public DataSource dataSource() {
        String url = getRequiredSetting("DB_URL");
        String username = getRequiredSetting("DB_USERNAME");
        String password = getRequiredSetting("DB_PASSWORD");

        BasicDataSource basicDataSource = new BasicDataSource();
        basicDataSource.setDriverClassName("org.postgresql.Driver");
        basicDataSource.setUrl(url);
        basicDataSource.setUsername(username);
        basicDataSource.setPassword(password);
        return basicDataSource;
    }

    //Читает настройку из VM options или переменных окружения
    private String getRequiredSetting(String name) {
        String value = System.getProperty(name);
        if (value == null || value.isBlank()) {
            value = System.getenv(name);
        }
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Не задана настройка " + name);
        }
        return value;
    }

    //Фабрика сессий Hibernate. @DependsOn("flyway") гарантирует, что миграции применятся раньше, чем Hibernate
    @Bean
    @DependsOn("flyway")
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        sessionFactory.setHibernateProperties(hibernateProperties());
        sessionFactory.setPackagesToScan("tms.c42onl.ecommerceproject.entity");
        return sessionFactory;
    }

    //Менеджер транзакций Spring для Hibernate.
    @Bean
    public HibernateTransactionManager transactionManager(LocalSessionFactoryBean sessionFactory) {
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();
        transactionManager.setSessionFactory(sessionFactory.getObject());
        return transactionManager;
    }

    //Настройки Hibernate
    private Properties hibernateProperties() {
        Properties properties = new Properties();
        properties.setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        properties.setProperty("hibernate.hbm2ddl.auto", "validate");
        properties.setProperty("hibernate.show_sql", "true");
        properties.setProperty("hibernate.format_sql", "true");
        return properties;
    }

    //Автоматический запуск миграций Flyway при старте приложения.
    @Bean(initMethod = "migrate")
    public Flyway flyway(DataSource dataSource) {
        return Flyway.configure()
                .dataSource(dataSource)
                .locations("classpath:db/migration")
                .load();
    }
}
