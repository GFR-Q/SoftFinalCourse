package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_ratings")
@Getter
@Setter
public class Rating extends BaseEntity {

    @ManyToOne
    private User user;

    @ManyToOne
    private Game game;

    @Column(name = "score")
    private int score;

    @Column(name = "rank")
    private String rank;
}

