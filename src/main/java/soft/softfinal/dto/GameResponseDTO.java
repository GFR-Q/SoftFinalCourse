package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GameResponseDTO {
    private Long id;
    private String name;
    private String description;
    private int play_time_hours;
}

