package hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Allergen;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.AllergenEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataJpaAllergenRepository extends JpaRepository<Allergen, Long> {
    List<Allergen> findByName(String name);
}
