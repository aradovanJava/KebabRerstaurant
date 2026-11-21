package hr.algebra.brjakpo._2026.project.kebabrerstaurant.service;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Meal;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository.SpringDataJpaMealRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class MealServiceImpl implements MealService {

    //private MealRepository mealRepository;
    private SpringDataJpaMealRepository mealRepository;

    @Override
    public List<Meal> getMeals() {
        //return mealRepository.getAllMeals();
        return mealRepository.findAll();
    }

    @Override
    public Meal saveNewMeal(Meal theMeal) {
        //return mealRepository.addMeal(theMeal);
        return mealRepository.save(theMeal);
    }

    @Override
    public void deleteMeal(Meal theMealToDelete) {
        //mealRepository.deleteMeal(theMealToDelete);
        mealRepository.delete(theMealToDelete);
    }

    @Override
    public Optional<Meal> getMealById(Long id) {
        //return mealRepository.getMealById(id);
        return mealRepository.findById(id);
    }

    @Override
    public void updateMeal(Long id, Meal theMealToUpdate) {
        //mealRepository.updateMeal(id, theMealToUpdate);
        mealRepository.save(theMealToUpdate);
    }


}
