package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.RatingRequestDTO;
import soft.softfinal.dto.RatingResponseDTO;
import soft.softfinal.services.RatingService;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_REVIEWER','ROLE_ADMIN')")
    public RatingResponseDTO create(@RequestBody RatingRequestDTO request) {
        return ratingService.create(request);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<RatingResponseDTO> getAll() {
        return ratingService.getAll();
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER','ROLE_REVIEWER')")
    public List<RatingResponseDTO> getByUser(@PathVariable Long userId) {
        return ratingService.getByUserId(userId);
    }

    @GetMapping("/game/{gameId}")
    public List<RatingResponseDTO> getByGame(@PathVariable Long gameId) {
        return ratingService.getByGameId(gameId);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void delete(@PathVariable Long id) {
        ratingService.delete(id);
    }
}
