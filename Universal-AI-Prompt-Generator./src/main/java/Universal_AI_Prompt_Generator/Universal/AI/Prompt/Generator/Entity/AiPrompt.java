package Universal_AI_Prompt_Generator.Universal.AI.Prompt.Generator.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.processing.Generated;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AiPrompt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false, columnDefinition = "TEXT")
    private  String generatePrompt;
}
