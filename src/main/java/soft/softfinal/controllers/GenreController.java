package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.GenreRequestDTO;
import soft.softfinal.dto.GenreResponseDTO;
import soft.softfinal.services.GenreService;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {
    private final GenreService facultyService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public GenreResponseDTO create(@RequestBody GenreRequestDTO request) {
        return facultyService.create(request);
    }

    @GetMapping
    public List<GenreResponseDTO> getAll() {
        return facultyService.getAll();
    }
}
