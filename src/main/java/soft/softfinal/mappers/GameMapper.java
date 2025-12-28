package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.GameRequestDTO;
import soft.softfinal.dto.GameResponseDTO;
import soft.softfinal.entity.Game;

@Mapper(componentModel = "spring")
public interface GameMapper {

    @Mapping(target = "playTimeHours", source = "play_time_hours")
    Game toEntity(GameRequestDTO dto);

    @Mapping(target = "play_time_hours", source = "playTimeHours")
    GameResponseDTO toResponseDTO(Game entity);
}
