package Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GeminiService {

    private final WebClient.Builder webClientBuilder;

    @Value("${gemini.api.url}")
    private String apiUrl;

    @Value("${gemini.api.key}")
    private String apiKey;

    public String generatePromptForGemini(String description) {
        WebClient client = WebClient.builder().build();

        String finalPrompt =
                "You are a world-class Senior Prompt Engineer and AI Prompt Architect.\n"
                        + "Your task is to transform a short user description into a highly detailed, professional, optimized, and AI-ready prompt.\n\n"
                        + "IMPORTANT RULES:\n"
                        + "- Analyze the user's intent carefully.\n"
                        + "- Expand the description into a complete professional prompt.\n"
                        + "- Add appropriate roles, objectives, instructions, constraints, and expected outputs.\n"
                        + "- Make the prompt detailed, structured, and ready to use with ChatGPT, Gemini, Claude, or any advanced AI model.\n"
                        + "- Do NOT return JSON.\n"
                        + "- Do NOT return metadata.\n"
                        + "- Do NOT explain prompt engineering.\n"
                        + "- Do NOT describe what you are doing.\n"
                        + "- Return ONLY the final optimized prompt.\n"
                        + "- Use professional formatting with headings, bullet points, and sections when helpful.\n\n"
                        + "User Description:\n"
                        + description;

        Map<String, Object> requestBody = Map.of("contents", new Object[]{
                Map.of("parts", new Object[]{
                        Map.of("text", finalPrompt)
                })
        }
        );
        try {
            String response = client.post()
                    .uri(apiUrl + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            return extractText(response);
        }
        catch (WebClientResponseException.TooManyRequests ex) {

            System.err.println("Rate limit exceeded");
            System.err.println(ex.getResponseBodyAsString());

            return "Gemini API rate limit exceeded. Please wait 1 minute and try again.";
        }
        catch (WebClientResponseException ex) {

            System.err.println("Status : " + ex.getStatusCode());
            System.err.println("Body : " + ex.getResponseBodyAsString());

            return "Gemini API Error : " + ex.getStatusCode();
        }
        catch (Exception ex) {

            ex.printStackTrace();
            return "Error while generating prompt.";
        }
    }

    public String extractText(String response) {

        try {
            ObjectMapper mapper = new ObjectMapper();

            JsonNode json = mapper.readTree(response);

            return json
                    .path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error parsing Gemini response: " + e.getMessage();
        }
    }


}