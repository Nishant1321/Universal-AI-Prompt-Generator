package Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Service;

import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.DTO.AiPromptRequest;
import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.DTO.AiPromptResponce;
import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Entity.AiPrompt;
import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Repository.AiPromptRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiPromptService {

    private final AiPromptRepo aiPromptRepo;
    private final GeminiService geminiService;


    public AiPromptResponce createAPrompt(AiPromptRequest aiPromptRequest) {

        String generatedPrompt=geminiService.generatePromptForGemini(aiPromptRequest.getDescription());
        generatedPrompt = cleanOutput(generatedPrompt);
        System.out.println(cleanOutput(generatedPrompt));

        AiPrompt aiPrompt= AiPrompt.builder()
                .description(aiPromptRequest.getDescription())
                .generatePrompt(generatedPrompt)
                .build();

        aiPrompt= aiPromptRepo.save(aiPrompt);
    return  MapToResopnce(aiPrompt)    ;
    }



    private AiPromptResponce MapToResopnce(AiPrompt aiPrompt) {
        AiPromptResponce aiPromptResponce=new AiPromptResponce();
        aiPromptResponce.setId(aiPrompt.getId());
        aiPromptResponce.setPromptResponce(aiPrompt.getGeneratePrompt());
        return aiPromptResponce;
    }
    private String cleanOutput(String text) {

        if (text == null) return "";

        return text
                .replace("\\n", "\n")
                .replace("\r\n", "\n")
                .replace("\\r", "")
                .replace("\\t", "    ")
                .replace("\\\"", "\"")
                .replace("```markdown", "")
                .replace("```", "")
                .trim();
    }
}
