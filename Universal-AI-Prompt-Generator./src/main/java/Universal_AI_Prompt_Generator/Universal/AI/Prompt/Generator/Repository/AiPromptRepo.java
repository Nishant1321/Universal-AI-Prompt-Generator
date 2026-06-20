package Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Repository;

import Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Entity.AiPrompt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiPromptRepo extends JpaRepository<AiPrompt, Long> {

}
