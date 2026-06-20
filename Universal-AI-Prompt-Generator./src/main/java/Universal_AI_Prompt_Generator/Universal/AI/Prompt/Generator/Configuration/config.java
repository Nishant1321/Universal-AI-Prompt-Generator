package Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class config {

    @Bean
    public WebClient.Builder webClientBuilder(){
        return WebClient.builder();
    }

}
