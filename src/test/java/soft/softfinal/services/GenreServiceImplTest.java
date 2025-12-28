package soft.softfinal.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soft.softfinal.dto.GenreRequestDTO;
import soft.softfinal.dto.GenreResponseDTO;
import soft.softfinal.entity.Genre;
import soft.softfinal.mappers.GenreMapper;
import soft.softfinal.repositories.GenreRepository;
import soft.softfinal.services.impl.GenreServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GenreServiceImplTest {

    @Mock
    private GenreRepository genreRepository;

    @Mock
    private GenreMapper genreMapper;

    @InjectMocks
    private GenreServiceImpl genreService;

    @Test
    void create_savesAndReturnsDto() {
        GenreRequestDTO req = GenreRequestDTO.builder()
                .name("Strategy")
                .description("Planning and tactics")
                .build();

        Genre entity = new Genre();
        entity.setName(req.getName());
        entity.setDescription(req.getDescription());

        Genre saved = new Genre();
        saved.setId(5L);
        saved.setName(entity.getName());
        saved.setDescription(entity.getDescription());

        GenreResponseDTO dto = GenreResponseDTO.builder()
                .id(5L)
                .name(saved.getName())
                .description(saved.getDescription())
                .build();

        when(genreMapper.toEntity(req)).thenReturn(entity);
        when(genreRepository.save(entity)).thenReturn(saved);
        when(genreMapper.toResponseDTO(saved)).thenReturn(dto);

        GenreResponseDTO result = genreService.create(req);

        assertNotNull(result);
        assertEquals(5L, result.getId());
        verify(genreRepository).save(entity);
    }
}
