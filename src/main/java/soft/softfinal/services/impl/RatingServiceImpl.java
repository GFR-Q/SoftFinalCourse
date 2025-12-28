package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.RatingRequestDTO;
import soft.softfinal.dto.RatingResponseDTO;
import soft.softfinal.entity.Rating;
import soft.softfinal.mappers.RatingMapper;
import soft.softfinal.repositories.RatingRepository;
import soft.softfinal.services.RatingService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final RatingRepository ratingRepository;
    private final RatingMapper ratingMapper;

    @Override
    public RatingResponseDTO create(RatingRequestDTO request) {
        Rating rating = ratingMapper.toEntity(request);

        int score = request.getScore();
        rating.setRank(calculateRank(score));

        return ratingMapper.toDto(ratingRepository.save(rating));
    }

    @Override
    public List<RatingResponseDTO> getAll() {
        return ratingRepository.findAll().stream()
                .map(ratingMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RatingResponseDTO> getByUserId(Long userId) {
        return ratingRepository.findAllByUserId(userId).stream()
                .map(ratingMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RatingResponseDTO> getByGameId(Long gameId) {
        return ratingRepository.findAllByGameId(gameId).stream()
                .map(ratingMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        ratingRepository.deleteById(id);
    }

    private String calculateRank(int score) {
        if (score >= 90) return "S";
        if (score >= 80) return "A";
        if (score >= 70) return "B";
        if (score >= 60) return "C";
        return "D";
    }
}
