package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.orm.jpa.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableAutoConfiguration
@ComponentScan(basePackages = {
		"app",
		"lib"
})
@EntityScan(basePackages = {
		"app.persistence.entities",
		"lib.persistence.entities.web_validators"
})
public class Launcher {

	public static void main(String[] args) {
		
		SpringApplication.run(Launcher.class, args);
	}

}
