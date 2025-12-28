package soft.softfinal.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import soft.softfinal.dto.UserRequestDTO;
import soft.softfinal.dto.UserResponseDTO;
import soft.softfinal.entity.Permission;
import soft.softfinal.entity.User;
import soft.softfinal.mappers.UserMapper;
import soft.softfinal.repositories.PermissionRepository;
import soft.softfinal.repositories.UserRepository;
import soft.softfinal.services.impl.UserServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PermissionRepository permissionRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void register_assignsRoleUser_andEncodesPassword() {
        UserRequestDTO req = UserRequestDTO.builder()
                .email("user@gamehub.kz")
                .password("1234")
                .fullName("Regular Player")
                .build();

        when(userRepository.findByEmail(req.getEmail())).thenReturn(null);

        User entity = new User();
        entity.setEmail(req.getEmail());
        entity.setFullName(req.getFullName());
        when(userMapper.toEntity(req)).thenReturn(entity);

        Permission roleUser = new Permission();
        roleUser.setId(2L);
        roleUser.setPermission("ROLE_USER");
        when(permissionRepository.findByPermission("ROLE_USER")).thenReturn(roleUser);

        when(passwordEncoder.encode("1234")).thenReturn("1234");

        User saved = new User();
        saved.setId(3L);
        saved.setEmail(req.getEmail());
        saved.setFullName(req.getFullName());
        saved.setRoles(List.of(roleUser));
        when(userRepository.save(any(User.class))).thenReturn(saved);

        UserResponseDTO dto = UserResponseDTO.builder().id(3L).email(req.getEmail()).build();
        when(userMapper.toResponseDTO(saved)).thenReturn(dto);

        UserResponseDTO result = userService.register(req);

        assertNotNull(result);
        assertEquals(3L, result.getId());

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        assertEquals("1234", captor.getValue().getPassword());
        assertEquals(1, captor.getValue().getRoles().size());
        assertEquals("ROLE_USER", captor.getValue().getRoles().get(0).getPermission());
        assertFalse(Boolean.TRUE.equals(captor.getValue().getBlocked()));
    }

    @Test
    void changePassword_checksOldPasswordAndUpdates() {
        User user = new User();
        user.setId(1L);
        user.setPassword("old");

        when(userRepository.findById(1L)).thenReturn(java.util.Optional.of(user));
        when(passwordEncoder.matches("old", "old")).thenReturn(true);
        when(passwordEncoder.encode("new")).thenReturn("new");

        boolean ok = userService.changePassword(1L, "old", "new");

        assertTrue(ok);
        verify(userRepository).save(user);
        assertEquals("new", user.getPassword());
    }
}
