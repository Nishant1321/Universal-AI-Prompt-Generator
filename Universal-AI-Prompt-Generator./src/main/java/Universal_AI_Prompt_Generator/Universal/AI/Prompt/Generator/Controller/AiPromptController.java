package Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Controller;

import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.DTO.AiPromptRequest;
import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.DTO.AiPromptResponce;
import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Service.AiPromptService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/api/aiprompt")
public class AiPromptController {

    private final AiPromptService aiPromptService;

    @PostMapping("/aipromptgenerate")
    public ResponseEntity<AiPromptResponce> createAPrompt(@RequestBody AiPromptRequest aiPromptRequest){
        return ResponseEntity.ok(aiPromptService.createAPrompt(aiPromptRequest));
    }



}
