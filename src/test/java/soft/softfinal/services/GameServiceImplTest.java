package soft.softfinal.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soft.softfinal.dto.GameRequestDTO;
import soft.softfinal.dto.GameResponseDTO;
import soft.softfinal.entity.Game;
import soft.softfinal.mappers.GameMapper;
import soft.softfinal.repositories.GameRepository;
import soft.softfinal.services.impl.GameServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GameServiceImplTest {

    @Mock
    private GameRepository gameRepository;

    @Mock
    private GameMapper gameMapper;

    @InjectMocks
    private GameServiceImpl gameService;

    @Test
    void create_savesEntityAndReturnsDto() {
        GameRequestDTO req = GameRequestDTO.builder()
                .name("Skybound Legends")
                .description("Open-world adventure")
                .play_time_hours(25)
                .build();

        Game entity = new Game();
        entity.setName(req.getName());
        entity.setDescription(req.getDescription());
        entity.setPlayTimeHours(req.getPlay_time_hours());

        Game saved = new Game();
        saved.setId(10L);
        saved.setName(entity.getName());
        saved.setDescription(entity.getDescription());
        saved.setPlayTimeHours(entity.getPlayTimeHours());

        GameResponseDTO dto = GameResponseDTO.builder()
                .id(10L)
                .name(saved.getName())
                .description(saved.getDescription())
                .play_time_hours(saved.getPlayTimeHours())
                .build();

        when(gameMapper.toEntity(req)).thenReturn(entity);
        when(gameRepository.save(any(Game.class))).thenReturn(saved);
        when(gameMapper.toResponseDTO(saved)).thenReturn(dto);

        GameResponseDTO result = gameService.create(req);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("Skybound Legends", result.getName());

        ArgumentCaptor<Game> captor = ArgumentCaptor.forClass(Game.class);
        verify(gameRepository).save(captor.capture());
        assertEquals("Skybound Legends", captor.getValue().getName());
        verify(gameMapper).toEntity(req);
        verify(gameMapper).toResponseDTO(saved);
    }
}
