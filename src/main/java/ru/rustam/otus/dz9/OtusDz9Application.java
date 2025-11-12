package ru.rustam.otus.dz9;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ru.rustam.otus.dz9.configuration.RedisConfiguration;

@SpringBootApplication
@EnableCaching
@EnableTransactionManagement
@ImportAutoConfiguration(classes = {RedisConfiguration.class})
@Slf4j
public class OtusDz9Application {

    public static void main(String[] args) {
        var ctx = SpringApplication.run(OtusDz9Application.class, args);
        var cf = ctx.getBean(RedisConnectionFactory.class);
        log.debug("Redis connection factory: {}", cf.getClass().getCanonicalName());
        log.debug("Connection check: {}", cf.getConnection().ping());
    }

}
