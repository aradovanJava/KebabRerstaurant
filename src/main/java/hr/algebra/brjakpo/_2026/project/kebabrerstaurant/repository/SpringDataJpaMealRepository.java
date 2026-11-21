package hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataJpaMealRepository extends JpaRepository<Meal, Long> {
}
