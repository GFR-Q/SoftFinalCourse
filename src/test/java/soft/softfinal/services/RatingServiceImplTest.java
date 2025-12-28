package soft.softfinal.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soft.softfinal.dto.RatingRequestDTO;
import soft.softfinal.dto.RatingResponseDTO;
import soft.softfinal.entity.Rating;
import soft.softfinal.mappers.RatingMapper;
import soft.softfinal.repositories.RatingRepository;
import soft.softfinal.services.impl.RatingServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RatingServiceImplTest {

    @Mock
    private RatingRepository ratingRepository;

    @Mock
    private RatingMapper ratingMapper;

    @InjectMocks
    private RatingServiceImpl ratingService;

    @Test
    void create_setsRankBasedOnScore_andSaves() {
        RatingRequestDTO req = RatingRequestDTO.builder()
                .userId(2L)
                .gameId(1L)
                .score(92)
                .rank(null)
                .build();

        Rating entity = new Rating();
        when(ratingMapper.toEntity(req)).thenReturn(entity);

        Rating saved = new Rating();
        saved.setId(1L);
        when(ratingRepository.save(any(Rating.class))).thenReturn(saved);

        RatingResponseDTO dto = RatingResponseDTO.builder().id(1L).build();
        when(ratingMapper.toDto(saved)).thenReturn(dto);

        RatingResponseDTO result = ratingService.create(req);

        assertEquals(1L, result.getId());

        ArgumentCaptor<Rating> captor = ArgumentCaptor.forClass(Rating.class);
        verify(ratingRepository).save(captor.capture());
        assertEquals("S", captor.getValue().getRank());
    }
}
