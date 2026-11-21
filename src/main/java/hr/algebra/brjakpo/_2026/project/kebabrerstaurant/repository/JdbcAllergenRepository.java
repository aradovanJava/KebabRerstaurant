package hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.mapper.JdbcMappers;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.AllergenEnum;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Meal;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcAllergenRepository implements AllergenRepository {

    private static final String SELECT_ALLERGEN = "SELECT * FROM ALLERGEN";

    private JdbcTemplate jdbcTemplate;

    public JdbcAllergenRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<AllergenEnum> findById(Long id) {
        try {
            return Optional.of(jdbcTemplate.queryForObject(SELECT_ALLERGEN + " WHERE id = ?",
                    new JdbcMappers.AllergenRowMapper(), id));
        }
        catch (IllegalArgumentException ex) {
            return Optional.empty();
        }
    }
}
