package hr.tvz.tourneyhub.tourneyhubapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "team")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 10)
    private String tag;

    @Column(name = "elo_rating")
    private Integer eloRating;

    @Column(nullable = false)
    private Integer wins;

    @Column(nullable = false)
    private Integer losses;
}
