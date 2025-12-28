package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.UserRequestDTO;
import soft.softfinal.dto.UserResponseDTO;
import soft.softfinal.entity.Permission;
import soft.softfinal.entity.User;
import soft.softfinal.mappers.UserMapper;
import soft.softfinal.repositories.PermissionRepository;
import soft.softfinal.repositories.UserRepository;
import soft.softfinal.services.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);
        if (Objects.nonNull(user)) {
            return user;
        }
        throw new UsernameNotFoundException("User Not Found");
    }

    @Override
    public UserResponseDTO register(UserRequestDTO request) {
        if (userRepository.findByEmail(request.getEmail()) != null) {
            return null;
        }
        User user = userMapper.toEntity(request);

        Permission defaultRole = permissionRepository.findByPermission("ROLE_USER");
        List<Permission> roles = new ArrayList<>();
        if (defaultRole != null) roles.add(defaultRole);
        user.setRoles(roles);

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setBlocked(false);

        return userMapper.toResponseDTO(userRepository.save(user));
    }

    @Override
    public UserResponseDTO adminCreate(UserRequestDTO request, String role) {
        if (userRepository.findByEmail(request.getEmail()) != null) {
            return null;
        }
        User user = userMapper.toEntity(request);

        String normalizedRole = (role == null || role.isBlank()) ? "ROLE_USER" : role.trim();
        Permission chosenRole = permissionRepository.findByPermission(normalizedRole);

        List<Permission> roles = new ArrayList<>();
        if (chosenRole != null) roles.add(chosenRole);
        user.setRoles(roles);

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setBlocked(false);

        return userMapper.toResponseDTO(userRepository.save(user));
    }

    @Override
    public UserResponseDTO updateProfile(Long id, String fullName) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) return null;

        user.setFullName(fullName);
        return userMapper.toResponseDTO(userRepository.save(user));
    }

    @Override
    public boolean changePassword(Long userId, String oldPass, String newPass) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return false;

        if (!passwordEncoder.matches(oldPass, user.getPassword())) return false;

        user.setPassword(passwordEncoder.encode(newPass));
        userRepository.save(user);
        return true;
    }

    @Override
    public UserResponseDTO blockUser(Long id, boolean blocked) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) return null;

        user.setBlocked(blocked);
        return userMapper.toResponseDTO(userRepository.save(user));
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getById(Long id) {
        return userRepository.findById(id).map(userMapper::toResponseDTO).orElse(null);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
