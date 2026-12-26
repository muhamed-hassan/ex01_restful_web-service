package app.infrastructure.configurations;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
@PropertySources({
    @PropertySource("classpath:jpa-extras.properties"),
    @PropertySource("classpath:web-transformers.properties")
})
public class ExternalConfigurationLoader {

}
