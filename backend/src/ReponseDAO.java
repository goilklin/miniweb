package minimweb.backend.src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReponseDAO {

    public String getRandomResponse() throws SQLException {

        String sql = "SELECT contenu FROM reponses ORDER BY RAND() LIMIT 1";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            if (resultSet.next()) {
                return resultSet.getString("contenu");
            }

            return null;
        }
    }
}