package hr.algebra.brjakpo._2026.project.kebabrerstaurant.service;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Allergen;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository.SpringDataJpaAllergenRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AllergenServiceImpl implements AllergenService {

    private SpringDataJpaAllergenRepository repository;

    @Override
    public List<Allergen> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Allergen> findByName(String name) {
        return repository.findByName(name);
    }
}
