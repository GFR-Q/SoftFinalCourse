package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.RatingRequestDTO;
import soft.softfinal.dto.RatingResponseDTO;
import soft.softfinal.entity.Rating;

@Mapper(componentModel = "spring", uses = {UserMapper.class, GameMapper.class})
public interface RatingMapper {

    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "game.id", source = "gameId")
    Rating toEntity(RatingRequestDTO dto);

    RatingResponseDTO toDto(Rating entity);
}
