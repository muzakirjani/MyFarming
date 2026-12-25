package com.farm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.PropertySource;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@EnableCaching
@PropertySource({ "classpath:message.properties" })
@OpenAPIDefinition(servers = {
		@Server(url = "${swagger.default.server.url}", description = "Default Server URL") }, info = @Info(title = "Farming Application"))
public class FarmingApplication extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(FarmingApplication.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(FarmingApplication.class, args);
	}
}
