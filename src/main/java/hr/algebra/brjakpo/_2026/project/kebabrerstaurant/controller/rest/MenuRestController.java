package hr.algebra.brjakpo._2026.project.kebabrerstaurant.controller.rest;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.dto.MealDto;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.form.MealForm;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Allergen;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Meal;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Menu;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.service.AllergenService;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.service.MealService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/menu")
@AllArgsConstructor
public class MenuRestController {

    private MealService mealService;
    private AllergenService allergenService;

    @GetMapping
    public ResponseEntity<List<Meal>> getMeals() {
        List<Meal> meals = mealService.getMeals();

        Menu menu = new Menu();
        menu.setMeals(meals);

        return new ResponseEntity<>(meals, HttpStatus.OK);
    }

    @PostMapping("/newMeal")
    public ResponseEntity<Meal> addMeal(@RequestBody MealDto mealDto) {
        Meal meal = new Meal();
        meal.setName(mealDto.getName());
        meal.setPrice(mealDto.getPrice());
        meal.setNormative(mealDto.getNormative());
        meal.setAllergen(mealDto.getAllergen());
        mealService.saveNewMeal(meal);
        return new ResponseEntity<>(meal, HttpStatus.OK);
    }

    @DeleteMapping("/meal/{id}")
    public ResponseEntity<?> deleteMeal(@PathVariable Long id) {
        Optional<Meal> mealToDeleteOptional = mealService.getMealById(id);

        if(mealToDeleteOptional.isPresent()) {
            mealService.deleteMeal(mealToDeleteOptional.get());
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
