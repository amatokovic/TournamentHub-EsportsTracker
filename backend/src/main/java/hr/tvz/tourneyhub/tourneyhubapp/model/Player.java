package hr.tvz.tourneyhub.tourneyhubapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(nullable = false, length = 50)
    private String username;

    @Column(length = 30)
    private String role;

    @Column(length = 60)
    private String country;
}
