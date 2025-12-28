package soft.softfinal.services;


import org.springframework.security.core.userdetails.UserDetailsService;
import soft.softfinal.dto.UserRequestDTO;
import soft.softfinal.dto.UserResponseDTO;

import java.util.List;

public interface UserService extends UserDetailsService {

    UserResponseDTO register(UserRequestDTO request);

    UserResponseDTO adminCreate(UserRequestDTO request, String role);

    UserResponseDTO updateProfile(Long id, String fullName);

    boolean changePassword(Long userId, String oldPass, String newPass);

    UserResponseDTO blockUser(Long id, boolean blocked);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getById(Long id);

    void deleteUser(Long id);
}
