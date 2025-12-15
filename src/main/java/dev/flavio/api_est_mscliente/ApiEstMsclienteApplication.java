package dev.flavio.api_est_mscliente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class ApiEstMsclienteApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiEstMsclienteApplication.class, args);
	}

}
