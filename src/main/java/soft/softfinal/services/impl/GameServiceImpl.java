package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.GameRequestDTO;
import soft.softfinal.dto.GameResponseDTO;
import soft.softfinal.entity.Game;
import soft.softfinal.mappers.GameMapper;
import soft.softfinal.repositories.GameRepository;
import soft.softfinal.services.GameService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {
    private final GameRepository courseRepository;
    private final GameMapper courseMapper;

    @Override
    public GameResponseDTO create(GameRequestDTO request) {
        return courseMapper.toResponseDTO(courseRepository.save(courseMapper.toEntity(request)));
    }

    @Override
    public List<GameResponseDTO> getAll() {
        List<Game> list = courseRepository.findAll();
        List<GameResponseDTO> dtos = new ArrayList<>();
        for (Game c : list) dtos.add(courseMapper.toResponseDTO(c));
        return dtos;
    }
}
