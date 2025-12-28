package soft.softfinal.services;

import soft.softfinal.dto.RatingRequestDTO;
import soft.softfinal.dto.RatingResponseDTO;

import java.util.List;

public interface RatingService {
    RatingResponseDTO create(RatingRequestDTO request);

    List<RatingResponseDTO> getAll();
    List<RatingResponseDTO> getByUserId(Long userId);
    List<RatingResponseDTO> getByGameId(Long gameId);

    void delete(Long id);
}
