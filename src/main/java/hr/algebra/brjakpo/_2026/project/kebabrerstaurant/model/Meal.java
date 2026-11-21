package hr.algebra.brjakpo._2026.project.kebabrerstaurant.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Meal {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal normative;

    @ManyToMany
    @JoinTable(name = "MEAL_ALLERGEN",
            joinColumns = @JoinColumn(name = "meal_id"),
            inverseJoinColumns = @JoinColumn(name = "allergen_id"))
    private List<Allergen> allergen;
}
