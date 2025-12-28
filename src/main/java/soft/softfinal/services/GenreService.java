package soft.softfinal.services;

import soft.softfinal.dto.GenreRequestDTO;
import soft.softfinal.dto.GenreResponseDTO;

import java.util.List;

public interface GenreService {
    GenreResponseDTO create(GenreRequestDTO request);
    List<GenreResponseDTO> getAll();
    GenreResponseDTO getById(Long id);
    GenreResponseDTO update(Long id, GenreRequestDTO request);
    void delete(Long id);
}
