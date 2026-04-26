package ru.netology.demospringboot.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.demospringboot.profiles.DevProfile;
import ru.netology.demospringboot.profiles.ProductionProfile;
import ru.netology.demospringboot.profiles.SystemProfile;

@Configuration
public class JavaConfig {

    @Bean
    @ConditionalOnProperty(name = "netology.profile.dev", havingValue = "true")
    public SystemProfile devProfile() {
        return new DevProfile();
    }

    @Bean
    @ConditionalOnProperty(
            name = "netology.profile.dev",
            havingValue = "false",
            matchIfMissing = true
    )
    public SystemProfile prodProfile() {
        return new ProductionProfile();
    }
}