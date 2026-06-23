package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Class for Managing the JDBC Connection to a SQLLite Database.
 * Allows SQL queries to be used with the SQLLite Databse in Java.
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class JDBCConnection {

    // Name of database file (contained in database folder)
    public static final String DATABASE = "jdbc:sqlite:database/Road_Accidents.db";

    /**
     * This creates a JDBC Object so we can keep talking to the database
     */
    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
    }

    // TODO: Keep adding more methods here to complete your milestone assessments

public int getTotalAccidents() {
    int count = 0;

    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);

        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT COUNT(*) AS total FROM Accident";

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            count = results.getInt("total");
        }

        statement.close();

    } catch (SQLException e) {
        System.err.println(e.getMessage());

    } finally {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return count;
}
public int getTotalPeopleInjured() {
    int total = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT SUM(NO_PERSONS_INJ_SERIOUS + NO_PERSONS_INJ_OTHER) AS total FROM Accident";

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            total = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return total;
}
public String getMostCommonLightingCondition() {
    String condition = "No data";
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
            SELECT Light_Condition.COND_NAME, COUNT(*) AS total
            FROM Accident
            JOIN Light_Condition
            ON Accident.LIGHT_CONDITION = Light_Condition.COND_ID
            GROUP BY Light_Condition.COND_NAME
            ORDER BY total DESC
            LIMIT 1
        """;
        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            condition = results.getString("COND_NAME");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return condition;
}
public String getMostCommonRoadSurfaceCondition() {
    String condition = "No data";
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
            SELECT Road_Surface_Cond.SURFACE_COND_DESC, COUNT(*) AS total
            FROM Accident
            JOIN Surface_Cond_Seq
            ON Accident.ACCIDENT_NO = Surface_Cond_Seq.ACCIDENT_NO
            JOIN Road_Surface_Cond
            ON Surface_Cond_Seq.SURFACE_COND = Road_Surface_Cond.SURFACE_COND
            GROUP BY Road_Surface_Cond.SURFACE_COND_DESC
            ORDER BY total DESC
            LIMIT 1
        """;

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            condition = results.getString("SURFACE_COND_DESC");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return condition;
}
public int getTotalSeriousInjuries() {
    int total = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT SUM(NO_PERSONS_INJ_SERIOUS) AS total FROM Accident";

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            total = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return total;
}
public int getTotalOtherInjuries() {
    int total = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT SUM(NO_PERSONS_INJ_OTHER) AS total FROM Accident";

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            total = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return total;
}
public int getAccidentCountByLighting(String lighting) {
    int count = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query;

        if (lighting == null || lighting.equals("")) {
            query = "SELECT COUNT(*) AS total FROM Accident";
        } else {
            query = """
                SELECT COUNT(*) AS total
                FROM Accident
                JOIN Light_Condition
                ON Accident.LIGHT_CONDITION = Light_Condition.COND_ID
                WHERE Light_Condition.COND_NAME = '""" + lighting + "'";
        }

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            count = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return count;
}
public int getFilteredAccidentCount(String lighting, String weather, String surface) {
    int count = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
            SELECT COUNT(DISTINCT Accident.ACCIDENT_NO) AS total
            FROM Accident
            LEFT JOIN Atmospheric_Cond_Seq
            ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
            LEFT JOIN Surface_Cond_Seq
            ON Accident.ACCIDENT_NO = Surface_Cond_Seq.ACCIDENT_NO
            WHERE 1 = 1
        """;

        if (lighting != null && !lighting.equals("")) {
            query = query + " AND Accident.LIGHT_CONDITION = " + lighting;
        }

        if (weather != null && !weather.equals("")) {
            query = query + " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
        }

        if (surface != null && !surface.equals("")) {
            query = query + " AND Surface_Cond_Seq.SURFACE_COND = " + surface;
        }

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            count = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return count;
}
public int getFilteredSeriousInjuries(String lighting, String weather, String surface) {
    int total = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
            SELECT SUM(Accident.NO_PERSONS_INJ_SERIOUS) AS total
            FROM Accident
            LEFT JOIN Atmospheric_Cond_Seq
            ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
            LEFT JOIN Surface_Cond_Seq
            ON Accident.ACCIDENT_NO = Surface_Cond_Seq.ACCIDENT_NO
            WHERE 1 = 1
        """;

        if (lighting != null && !lighting.equals("")) {
            query += " AND Accident.LIGHT_CONDITION = " + lighting;
        }

        if (weather != null && !weather.equals("")) {
            query += " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
        }

        if (surface != null && !surface.equals("")) {
            query += " AND Surface_Cond_Seq.SURFACE_COND = " + surface;
        }

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            total = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return total;
}

public int getFilteredOtherInjuries(String lighting, String weather, String surface) {
    int total = 0;
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
            SELECT SUM(Accident.NO_PERSONS_INJ_OTHER) AS total
            FROM Accident
            LEFT JOIN Atmospheric_Cond_Seq
            ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
            LEFT JOIN Surface_Cond_Seq
            ON Accident.ACCIDENT_NO = Surface_Cond_Seq.ACCIDENT_NO
            WHERE 1 = 1
        """;

        if (lighting != null && !lighting.equals("")) {
            query += " AND Accident.LIGHT_CONDITION = " + lighting;
        }

        if (weather != null && !weather.equals("")) {
            query += " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
        }

        if (surface != null && !surface.equals("")) {
            query += " AND Surface_Cond_Seq.SURFACE_COND = " + surface;
        }

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            total = results.getInt("total");
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return total;
}

public String[][] getFilteredInjurySummary(String lighting, String weather, String ageGroup) {
        String[][] results = new String[0][0];
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT
                    Injury.INJ_LEVEL_DESC,
                    COUNT(*) AS total,
                    SUM(CASE WHEN Person.TAKEN_HOSPITAL = 'Y' THEN 1 ELSE 0 END) AS hospitalised,
                    SUM(CASE WHEN Person.EJECTED_CODE IN (1,2,3) THEN 1 ELSE 0 END) AS ejected
                FROM Person
                JOIN Accident ON Person.ACCIDENT_NO = Accident.ACCIDENT_NO
                JOIN Injury ON Person.INJ_LEVEL = Injury.INJ_LEVEL
                LEFT JOIN Atmospheric_Cond_Seq ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
                WHERE 1=1
            """;

            if (lighting != null && !lighting.equals("")) {
                query += " AND Accident.LIGHT_CONDITION = " + lighting;
            }
            if (weather != null && !weather.equals("")) {
                query += " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
            }
            if (ageGroup != null && !ageGroup.equals("")) {
                query += " AND Person.AGE_GROUP = '" + ageGroup + "'";
            }

            query += " GROUP BY Injury.INJ_LEVEL, Injury.INJ_LEVEL_DESC ORDER BY Injury.INJ_LEVEL";

            ResultSet rs = statement.executeQuery(query);

            java.util.List<String[]> rows = new java.util.ArrayList<>();
            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("INJ_LEVEL_DESC"),
                    rs.getString("total"),
                    rs.getString("hospitalised"),
                    rs.getString("ejected")
                });
            }
            results = rows.toArray(new String[0][0]);
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }

        return results;
    }

    /**
     * Returns total hospitalised count for filtered conditions.
     */
    public int getFilteredHospitalised(String lighting, String weather, String ageGroup) {
        int total = 0;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT SUM(CASE WHEN Person.TAKEN_HOSPITAL = 'Y' THEN 1 ELSE 0 END) AS total
                FROM Person
                JOIN Accident ON Person.ACCIDENT_NO = Accident.ACCIDENT_NO
                LEFT JOIN Atmospheric_Cond_Seq ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
                WHERE 1=1
            """;

            if (lighting != null && !lighting.equals("")) {
                query += " AND Accident.LIGHT_CONDITION = " + lighting;
            }
            if (weather != null && !weather.equals("")) {
                query += " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
            }
            if (ageGroup != null && !ageGroup.equals("")) {
                query += " AND Person.AGE_GROUP = '" + ageGroup + "'";
            }

            ResultSet rs = statement.executeQuery(query);
            if (rs.next()) total = rs.getInt("total");
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return total;
    }

    /**
     * Returns total ejected count for filtered conditions.
     */
    public int getFilteredEjected(String lighting, String weather, String ageGroup) {
        int total = 0;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT SUM(CASE WHEN Person.EJECTED_CODE IN (1,2,3) THEN 1 ELSE 0 END) AS total
                FROM Person
                JOIN Accident ON Person.ACCIDENT_NO = Accident.ACCIDENT_NO
                LEFT JOIN Atmospheric_Cond_Seq ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
                WHERE 1=1
            """;

            if (lighting != null && !lighting.equals("")) {
                query += " AND Accident.LIGHT_CONDITION = " + lighting;
            }
            if (weather != null && !weather.equals("")) {
                query += " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
            }
            if (ageGroup != null && !ageGroup.equals("")) {
                query += " AND Person.AGE_GROUP = '" + ageGroup + "'";
            }

            ResultSet rs = statement.executeQuery(query);
            if (rs.next()) total = rs.getInt("total");
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return total;
    }

    /**
     * Returns total fatalities for filtered conditions.
     */
    public int getFilteredFatalities(String lighting, String weather, String ageGroup) {
        int total = 0;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT COUNT(*) AS total
                FROM Person
                JOIN Accident ON Person.ACCIDENT_NO = Accident.ACCIDENT_NO
                LEFT JOIN Atmospheric_Cond_Seq ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
                WHERE Person.INJ_LEVEL = 1
            """;

            if (lighting != null && !lighting.equals("")) {
                query += " AND Accident.LIGHT_CONDITION = " + lighting;
            }
            if (weather != null && !weather.equals("")) {
                query += " AND Atmospheric_Cond_Seq.ATMOSPH_COND = " + weather;
            }
            if (ageGroup != null && !ageGroup.equals("")) {
                query += " AND Person.AGE_GROUP = '" + ageGroup + "'";
            }

            ResultSet rs = statement.executeQuery(query);
            if (rs.next()) total = rs.getInt("total");
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return total;
    }

    public String[][] getAboveAverageInjuryRateByAge() {
        String[][] results = new String[0][0];
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT AGE_GROUP, total_people, serious_or_fatal,
                       ROUND(CAST(serious_or_fatal AS FLOAT) / total_people * 100, 1) AS injury_rate
                FROM (
                    SELECT Person.AGE_GROUP,
                           COUNT(*) AS total_people,
                           SUM(CASE WHEN Person.INJ_LEVEL IN (1,2) THEN 1 ELSE 0 END) AS serious_or_fatal
                    FROM Person
                    WHERE Person.AGE_GROUP != 'Unknown'
                    GROUP BY Person.AGE_GROUP
                ) sub
                WHERE CAST(serious_or_fatal AS FLOAT) / total_people > (
                    SELECT AVG(CAST(serious_or_fatal AS FLOAT) / total_people)
                    FROM (
                        SELECT Person.AGE_GROUP,
                               COUNT(*) AS total_people,
                               SUM(CASE WHEN Person.INJ_LEVEL IN (1,2) THEN 1 ELSE 0 END) AS serious_or_fatal
                        FROM Person
                        WHERE Person.AGE_GROUP != 'Unknown'
                        GROUP BY Person.AGE_GROUP
                    ) inner_sub
                )
                ORDER BY injury_rate DESC
            """;

            ResultSet rs = statement.executeQuery(query);
            java.util.List<String[]> rows = new java.util.ArrayList<>();
            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("AGE_GROUP"),
                    rs.getString("total_people"),
                    rs.getString("serious_or_fatal"),
                    rs.getString("injury_rate")
                });
            }
            results = rows.toArray(new String[0][0]);
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }

        return results;
    }

    /**
     * Returns the average serious/fatal injury rate across all age groups (as a percentage).
     */
    public double getAverageInjuryRate() {
        double avg = 0;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT AVG(CAST(serious_or_fatal AS FLOAT) / total_people * 100) AS avg_rate
                FROM (
                    SELECT Person.AGE_GROUP,
                           COUNT(*) AS total_people,
                           SUM(CASE WHEN Person.INJ_LEVEL IN (1,2) THEN 1 ELSE 0 END) AS serious_or_fatal
                    FROM Person
                    WHERE Person.AGE_GROUP != 'Unknown'
                    GROUP BY Person.AGE_GROUP
                ) sub
            """;

            ResultSet rs = statement.executeQuery(query);
            if (rs.next()) avg = Math.round(rs.getDouble("avg_rate") * 10.0) / 10.0;
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }

        return avg;
    }

    /**
     * Returns lighting conditions where hospitalisation rate is above average.
     * Each row: [COND_NAME, total_people, hospitalised, hosp_rate_percent]
     */
    public String[][] getAboveAverageHospRateByLighting() {
        String[][] results = new String[0][0];
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                SELECT COND_NAME, total_people, hospitalised,
                       ROUND(CAST(hospitalised AS FLOAT) / total_people * 100, 1) AS hosp_rate
                FROM (
                    SELECT Light_Condition.COND_NAME,
                           COUNT(*) AS total_people,
                           SUM(CASE WHEN Person.TAKEN_HOSPITAL = 'Y' THEN 1 ELSE 0 END) AS hospitalised
                    FROM Person
                    JOIN Accident ON Person.ACCIDENT_NO = Accident.ACCIDENT_NO
                    JOIN Light_Condition ON Accident.LIGHT_CONDITION = Light_Condition.COND_ID
                    GROUP BY Light_Condition.COND_NAME
                ) sub
                WHERE CAST(hospitalised AS FLOAT) / total_people > (
                    SELECT AVG(CAST(hospitalised AS FLOAT) / total_people)
                    FROM (
                        SELECT Light_Condition.COND_NAME,
                               COUNT(*) AS total_people,
                               SUM(CASE WHEN Person.TAKEN_HOSPITAL = 'Y' THEN 1 ELSE 0 END) AS hospitalised
                        FROM Person
                        JOIN Accident ON Person.ACCIDENT_NO = Accident.ACCIDENT_NO
                        JOIN Light_Condition ON Accident.LIGHT_CONDITION = Light_Condition.COND_ID
                        GROUP BY Light_Condition.COND_NAME
                    ) inner_sub
                )
                ORDER BY hosp_rate DESC
            """;

            ResultSet rs = statement.executeQuery(query);
            java.util.List<String[]> rows = new java.util.ArrayList<>();
            while (rs.next()) {
                rows.add(new String[]{
                    rs.getString("COND_NAME"),
                    rs.getString("total_people"),
                    rs.getString("hospitalised"),
                    rs.getString("hosp_rate")
                });
            }
            results = rows.toArray(new String[0][0]);
            statement.close();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }

        
        return results;
    }
    public ArrayList<String[]> getTopConditionCombinations() {
    ArrayList<String[]> rows = new ArrayList<>();
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
        SELECT 
            Amospheric_Cond.ATMOSPH_COND_DESC AS weather,
            Light_Condition.COND_NAME AS lighting,
            Road_Surface_Cond.SURFACE_COND_DESC AS surface,
            COUNT(DISTINCT Accident.ACCIDENT_NO) AS total

        FROM Accident
        LEFT JOIN Atmospheric_Cond_Seq
            ON Accident.ACCIDENT_NO = Atmospheric_Cond_Seq.ACCIDENT_NO
        LEFT JOIN Amospheric_Cond
            ON Atmospheric_Cond_Seq.ATMOSPH_COND = Amospheric_Cond.ATMOSPH_COND
        LEFT JOIN Surface_Cond_Seq
            ON Accident.ACCIDENT_NO = Surface_Cond_Seq.ACCIDENT_NO
        LEFT JOIN Road_Surface_Cond
            ON Surface_Cond_Seq.SURFACE_COND = Road_Surface_Cond.SURFACE_COND
        LEFT JOIN Light_Condition
            ON Accident.LIGHT_CONDITION = Light_Condition.COND_ID
        GROUP BY
            Amospheric_Cond.ATMOSPH_COND_DESC,
            Light_Condition.COND_NAME,
            Road_Surface_Cond.SURFACE_COND_DESC
        ORDER BY total DESC
        LIMIT 5
        """;

        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            String[] row = {
                results.getString("weather"),
                results.getString("lighting"),
                results.getString("surface"),
                String.valueOf(results.getInt("total"))
            };

            rows.add(row);
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    return rows;
}
public String getMostCommonWeather() {
    String weather = "No data";
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = """
            SELECT Amospheric_Cond.ATMOSPH_COND_DESC AS weather,
                   COUNT(*) AS total
            FROM Atmospheric_Cond_Seq
            JOIN Amospheric_Cond
                ON Atmospheric_Cond_Seq.ATMOSPH_COND = Amospheric_Cond.ATMOSPH_COND
            GROUP BY Amospheric_Cond.ATMOSPH_COND_DESC
            ORDER BY total DESC
            LIMIT 1
        """;

        ResultSet results = statement.executeQuery(query);

        if (results.next()) {
            weather = results.getString("weather");
        }

        statement.close();

    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    return weather;
}
}
