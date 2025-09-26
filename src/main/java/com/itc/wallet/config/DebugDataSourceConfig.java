package com.itc.wallet.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;

@Configuration
class DebugDataSourceConfig {
    @Bean
    ApplicationRunner printDsInfo(DataSource ds) {
        return args -> {
            try (Connection c = ds.getConnection()) {
                System.out.println("== DS URL   : " + c.getMetaData().getURL());
                System.out.println("== DS User  : " + c.getMetaData().getUserName());
                System.out.println("== DS Schema: " + c.getSchema());
            }
        };
    }
}
