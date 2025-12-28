package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.UserRequestDTO;
import soft.softfinal.dto.UserResponseDTO;
import soft.softfinal.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody UserRequestDTO request) {
        return userService.register(request);
    }

    @PostMapping("/admin-create")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public UserResponseDTO adminCreate(@RequestBody UserRequestDTO request,
                                       @RequestParam(defaultValue = "ROLE_USER") String role) {
        return userService.adminCreate(request, role);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserResponseDTO> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public UserResponseDTO getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @PutMapping("/{id}/profile")
    @PreAuthorize("isAuthenticated()")
    public UserResponseDTO updateProfile(@PathVariable Long id, @RequestParam String fullName) {
        return userService.updateProfile(id, fullName);
    }

    @PutMapping("/{id}/change-password")
    @PreAuthorize("isAuthenticated()")
    public String changePassword(@PathVariable Long id,
                                 @RequestParam String oldPass,
                                 @RequestParam String newPass) {
        boolean success = userService.changePassword(id, oldPass, newPass);
        return success ? "Пароль успешно изменен" : "Ошибка: старый пароль неверный";
    }

    @PutMapping("/{id}/block")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public UserResponseDTO block(@PathVariable Long id, @RequestParam boolean blocked) {
        return userService.blockUser(id, blocked);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
