package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import soft.softfinal.dto.GenreRequestDTO;
import soft.softfinal.dto.GenreResponseDTO;
import soft.softfinal.entity.Genre;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    Genre toEntity(GenreRequestDTO dto);
    GenreResponseDTO toResponseDTO(Genre entity);
}