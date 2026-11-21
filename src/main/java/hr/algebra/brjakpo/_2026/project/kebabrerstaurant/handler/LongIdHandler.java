package hr.algebra.brjakpo._2026.project.kebabrerstaurant.handler;

import org.springframework.jdbc.core.RowCallbackHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LongIdHandler implements RowCallbackHandler {
    List<Long> allergenIds;

    public LongIdHandler() {
        allergenIds = new ArrayList<>();
    }

    public List<Long> getAllergenIds() {
        return allergenIds;
    }

    @Override
    public void processRow(ResultSet rs) throws SQLException {
        Long allergenId = rs.getLong("allergen_id");
        allergenIds.add(allergenId);
    }

}
