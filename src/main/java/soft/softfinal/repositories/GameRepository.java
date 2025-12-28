package soft.softfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soft.softfinal.entity.Game;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
}