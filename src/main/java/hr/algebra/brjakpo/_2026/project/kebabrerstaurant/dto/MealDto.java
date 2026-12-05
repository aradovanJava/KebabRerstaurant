package hr.algebra.brjakpo._2026.project.kebabrerstaurant.dto;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Allergen;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class MealDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal normative;
    private List<Allergen> allergen;
}
