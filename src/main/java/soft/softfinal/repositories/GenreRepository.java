package soft.softfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soft.softfinal.entity.Genre;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
}
