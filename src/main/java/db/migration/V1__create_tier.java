package db.migration;

import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;

import java.sql.Statement;

public class V1__create_tier extends BaseJavaMigration {
    @Override
    public void migrate(Context context) throws Exception {
        try (Statement statement = context.getConnection().createStatement()) {
            statement.execute("CREATE TABLE tier (" + "id INT PRIMARY KEY AUTO_INCREMENT, " + "tiername VARCHAR(100) NOT NULL, " + "tieralter INT, " + "rasse VARCHAR(100), " + "krankheit VARCHAR(200)" + ")");
        }
    }
}
