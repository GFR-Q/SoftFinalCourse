package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.GenreRequestDTO;
import soft.softfinal.dto.GenreResponseDTO;
import soft.softfinal.entity.Genre;
import soft.softfinal.mappers.GenreMapper;
import soft.softfinal.repositories.GenreRepository;
import soft.softfinal.services.GenreService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {
    private final GenreRepository facultyRepository;
    private final GenreMapper facultyMapper;

    @Override
    public GenreResponseDTO create(GenreRequestDTO request) {
        Genre faculty = facultyMapper.toEntity(request);
        return facultyMapper.toResponseDTO(facultyRepository.save(faculty));
    }

    @Override
    public List<GenreResponseDTO> getAll() {
        List<Genre> list = facultyRepository.findAll();
        List<GenreResponseDTO> dtos = new ArrayList<>();
        for (Genre f : list) dtos.add(facultyMapper.toResponseDTO(f));
        return dtos;
    }

    @Override
    public GenreResponseDTO getById(Long id) {
        Genre faculty = facultyRepository.findById(id).orElse(null);
        return (faculty != null) ? facultyMapper.toResponseDTO(faculty) : null;
    }

    @Override
    public GenreResponseDTO update(Long id, GenreRequestDTO request) {
        Genre existing = facultyRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(request.getName());
            existing.setDescription(request.getDescription());
            return facultyMapper.toResponseDTO(facultyRepository.save(existing));
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        facultyRepository.deleteById(id);
    }
}
