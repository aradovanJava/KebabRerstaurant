package hr.algebra.brjakpo._2026.project.kebabrerstaurant.mapper;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.AllergenEnum;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.Meal;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcMappers {

    public static class AllergenRowMapper implements RowMapper<AllergenEnum> {
        @Override
        public AllergenEnum mapRow(ResultSet rs, int rowNum) throws SQLException {
            String allergenName = rs.getString("name");
            return AllergenEnum.valueOf(allergenName);
        }
    }

    public static class MealRowMapper implements RowMapper<Meal> {
        @Override
        public Meal mapRow(ResultSet rs, int rowNum) throws SQLException {
            Meal theMeal = new Meal();
            theMeal.setId(rs.getLong("id"));
            theMeal.setPrice(rs.getBigDecimal("price"));
            theMeal.setNormative(rs.getBigDecimal("normative"));
            theMeal.setName(rs.getString("name"));
            theMeal.setDescription(rs.getString("description"));
            return theMeal;
        }
    }
}
