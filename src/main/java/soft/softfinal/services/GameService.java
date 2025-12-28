package soft.softfinal.services;

import soft.softfinal.dto.GameRequestDTO;
import soft.softfinal.dto.GameResponseDTO;

import java.util.List;

public interface GameService {
    GameResponseDTO create(GameRequestDTO request);
    List<GameResponseDTO> getAll();
}