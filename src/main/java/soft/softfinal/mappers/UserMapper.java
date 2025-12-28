package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.UserRequestDTO;
import soft.softfinal.dto.UserResponseDTO;
import soft.softfinal.entity.User;

@Mapper(componentModel = "spring", uses = {PermissionMapper.class})
public interface UserMapper {

    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "blocked", ignore = true)
    User toEntity(UserRequestDTO dto);

    UserResponseDTO toResponseDTO(User entity);
}
