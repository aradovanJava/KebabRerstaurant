package hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.AllergenEnum;

import java.util.Optional;

public interface AllergenRepository {
    Optional<AllergenEnum> findById(Long id);
}
