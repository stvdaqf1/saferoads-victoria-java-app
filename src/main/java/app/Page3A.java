package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class Page3A implements Handler {

    public static final String URL = "3A";

    @Override
    public void handle(Context context) throws Exception {

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<String[]> combinations = jdbc.getTopConditionCombinations();
        String mostCommonWeather = jdbc.getMostCommonWeather();
        String mostCommonSurface = jdbc.getMostCommonRoadSurfaceCondition();

        String topCombination = "No data";

        if (combinations.size() > 0) {
            String[] top = combinations.get(0);
            topCombination = top[0] + " + " + top[1] + " + " + top[2];
        }

        String html = "<html>";

        html += "<head>";
        html += "<title>High Risk Condition Discovery</title>";
        html += "<link rel='stylesheet' type='text/css' href='common.css' />";
        html += "</head>";

        html += "<body>";

        html += """
            <div class='topnav'>
                <a href='/'>SafeRoads Victoria</a>
                <a href='2X'>Crash Condition Analysis</a>
                <a href='3A'>High Risk Discovery</a>
                <a href='1B'>Our Mission</a>
                <a href='2B'>Accident Information</a>
                <a href='3B'>Discover Trends</a>
            </div>

            <div class='header'>
                <h1>High Risk Condition Discovery</h1>
                <p>Discover patterns and trends in road incidents across different environmental conditions.</p>
            </div>

            <div class='content'>
                <div class='card-container'>
        """;

        html += "<div class='fact-card'>";
        html += "<h3>Most Common Condition Combination</h3>";
        html += "<p>" + topCombination + "</p>";
        html += "</div>";



        html += "<div class='fact-card'>";
        html += "<h3>Most Common Weather</h3>";
        html += "<p>" + mostCommonWeather + "</p>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Most Common Road Surface</h3>";
        html += "<p>" + mostCommonSurface + "</p>";
        html += "</div>";

        html += """
                </div>
        """;

        html += """

                <div class='why-section'>
                    <h2>Environmental Risk Discovery</h2>
                    <p>This page uses database results to identify combinations of weather, lighting, and road surface conditions associated with higher accident counts.</p>
                </div>

                <div class='why-section'>
                    <h2>Top Condition Combinations</h2>

                    <table>
                        <tr>
                            <th>Rank</th>
                            <th>Weather</th>
                            <th>Lighting</th>
                            <th>Road Surface</th>
                            <th>Total Accidents</th>
                        </tr>
        """;

        int rank = 1;

        for (String[] row : combinations) {
            html += "<tr>";
            html += "<td>" + rank + "</td>";
            html += "<td>" + row[0] + "</td>";
            html += "<td>" + row[1] + "</td>";
            html += "<td>" + row[2] + "</td>";
            html += "<td>" + row[3] + "</td>";
            html += "</tr>";

            rank++;
        }

        html += """
                    </table>
                </div>

                <div class='why-section'>
                    <h2>Safety Recommendations</h2>
                    <p>Learner drivers should be extra cautious when multiple risk factors combine, such as poor lighting, wet roads, or difficult weather conditions.</p>
                </div>
            </div>

            <div class='footer'>
                <p><strong>SafeRoads Victoria</strong></p>
                <p>Team Members: Rikhil Chandra s4164704 and Steve s4246395</p>
            </div>
        """;

        html += "</body>";
        html += "</html>";

        context.html(html);
    }
}