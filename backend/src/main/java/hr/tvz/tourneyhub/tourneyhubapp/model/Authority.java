package hr.tvz.tourneyhub.tourneyhubapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "authority")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Authority {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
