package hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.handler.LongIdHandler;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.mapper.JdbcMappers;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.AllergenEnum;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Meal;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Primary
@Repository
public class JdbcMealRepository implements MealRepository {

    private static final String SELECT_MEALS = "SELECT * FROM MEAL";
    private static final String SELECT_ALL_ALLERGENS_FOR_MEAL =
            "SELECT * FROM MEAL_ALLERGEN WHERE meal_id = ?";

    private JdbcTemplate jdbcTemplate;
    private AllergenRepository allergenRepository;

    public JdbcMealRepository(final JdbcTemplate jdbcTemplate, AllergenRepository allergenRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.allergenRepository = allergenRepository;
    }

    @Override
    public List<Meal> getAllMeals() {
        List<Meal> mealList = jdbcTemplate.query(SELECT_MEALS, new JdbcMappers.MealRowMapper());
        /*
        for(Meal meal : mealList) {
            meal.setAllergen(findAllergensForMeal(meal.getId()));
        }

         */
        return mealList;
    }

    @Override
    public Meal addMeal(Meal theMeal) {
        return null;
    }

    @Override
    public void deleteMeal(Meal theMealToDelete) {

    }

    @Override
    public Optional<Meal> getMealById(Long id) {
        return Optional.empty();
    }

    @Override
    public void updateMeal(Long id, Meal theMealToUpdate) {

    }

    private List<AllergenEnum> findAllergensForMeal(Long mealId){
        LongIdHandler idHandler = new LongIdHandler();

        jdbcTemplate.query(SELECT_ALL_ALLERGENS_FOR_MEAL, new Object[]{mealId}, idHandler);

        List<Long> allergenIds = idHandler.getAllergenIds();
        List<AllergenEnum> allergenList = new ArrayList<>();

        allergenIds.stream().forEach(allergenId->
                allergenRepository.findById(allergenId).ifPresent(allergenList::add));

        return allergenList;
    }
}
