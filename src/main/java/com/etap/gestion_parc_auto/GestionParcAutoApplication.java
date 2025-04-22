package com.etap.gestion_parc_auto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.etap.gestion_parc_auto.security.JwtProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class GestionParcAutoApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionParcAutoApplication.class, args);
    }
}
