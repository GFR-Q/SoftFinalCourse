package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.GameRequestDTO;
import soft.softfinal.dto.GameResponseDTO;
import soft.softfinal.services.GameService;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {
    private final GameService courseService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public GameResponseDTO create(@RequestBody GameRequestDTO request) {
        return courseService.create(request);
    }

    @GetMapping
    public List<GameResponseDTO> getAll() {
        return courseService.getAll();
    }
}