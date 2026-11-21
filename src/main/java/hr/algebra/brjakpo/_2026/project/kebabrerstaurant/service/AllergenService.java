package hr.algebra.brjakpo._2026.project.kebabrerstaurant.service;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Allergen;

import java.util.List;

public interface AllergenService {
    List<Allergen> findAll();
    List<Allergen> findByName(String name);
}
