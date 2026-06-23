package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class Page3B implements Handler {

    public static final String URL = "3B";

    @Override
    public void handle(Context context) throws Exception {

        JDBCConnection jdbc = new JDBCConnection();

        String[][] aboveAvgAgeGroups = jdbc.getAboveAverageInjuryRateByAge();
        double     avgInjuryRate     = jdbc.getAverageInjuryRate();
        String[][] aboveAvgLighting  = jdbc.getAboveAverageHospRateByLighting();

        String html = "<html>";

        html += "<head>";
        html += "<title>Discover Trends - SafeRoads Victoria</title>";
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
                <h1>Discover More on Accident Data</h1>
                <p>Uncover which age groups and lighting conditions are statistically above average for serious injuries and hospitalisation.</p>
            </div>

            <div class='content'>
        """;

        html += """
                <div class='why-section'>
                    <h2>Age Groups with Above-Average Serious Injury Rates</h2>
        """;

        html += "<p>The overall average serious or fatal injury rate across all age groups is <strong>"
              + avgInjuryRate + "%</strong>. "
              + "The age groups below all exceed this average, meaning people in these groups are "
              + "statistically more likely to suffer serious or fatal injuries when involved in a crash.</p>";

        html += "</div>";

        html += "<div class='card-container'>";

        for (String[] row : aboveAvgAgeGroups) {
            html += "<div class='fact-card'>";
            html += "<h3>Age Group: " + row[0] + "</h3>";
            html += "<p>" + row[3] + "%</p>";
            html += "<small>Serious/Fatal Injury Rate</small>";
            html += "<br><small>" + row[2] + " serious/fatal of " + row[1] + " total people</small>";
            html += "</div>";
        }

        html += "</div>";

        html += """
                <div class='why-section'>
                    <h2>Lighting Conditions with Above-Average Hospitalisation Rates</h2>
                    <p>These lighting conditions result in a higher-than-average proportion of people being
                    taken to hospital after a crash. This helps identify when conditions are most dangerous
                    for drivers of all experience levels.</p>
                    <table>
                        <tr>
                            <th>Lighting Condition</th>
                            <th>Total People Involved</th>
                            <th>Hospitalised</th>
                            <th>Hospitalisation Rate</th>
                        </tr>
        """;

        for (String[] row : aboveAvgLighting) {
            html += "<tr>";
            html += "<td>" + row[0] + "</td>";
            html += "<td>" + row[1] + "</td>";
            html += "<td>" + row[2] + "</td>";
            html += "<td><strong>" + row[3] + "%</strong></td>";
            html += "</tr>";
        }

        html += """
                    </table>
                </div>
        """;

        html += """
                <div class='why-section'>
                    <h2>Key Findings</h2>
        """;

        html += "<ul>";
        if (aboveAvgAgeGroups.length > 0) {
            html += "<li>The <strong>" + aboveAvgAgeGroups[0][0] + "</strong> age group has the highest "
                  + "serious/fatal injury rate at <strong>" + aboveAvgAgeGroups[0][3] + "%</strong> "
                  + "compared to the overall average of " + avgInjuryRate + "%.</li>";
        }
        html += "<li>Young drivers (16-21) and older drivers (65+) both appear above average, "
              + "highlighting that both inexperience and age-related factors increase crash severity.</li>";
        if (aboveAvgLighting.length > 0) {
            html += "<li>The lighting condition <strong>" + aboveAvgLighting[0][0] + "</strong> has the "
                  + "highest hospitalisation rate at <strong>" + aboveAvgLighting[0][3] + "%</strong>.</li>";
        }
        html += "<li>These findings suggest that targeted road safety messaging for young and older "
              + "drivers, especially around night driving, could have the greatest impact.</li>";
        html += "</ul>";

        html += "</div>";

        html += """
                <div class='why-section'>
                    <h2>What This Means For Our Users</h2>
                </div>

                <div class='card-container'>
                    <div class='fact-card'>
                        <h3>For Emily (Learner Driver, 18)</h3>
                        <p>As an 18-21 year old, Emily's age group appears in the above-average risk list.
                        As a learner driver she is statistically more vulnerable to serious injury.
                        She should take extra care in dark lighting conditions and always wear her seatbelt.</p>
                    </div>

                    <div class='fact-card'>
                        <h3>For Robert (Senior Driver, 71)</h3>
                        <p>Drivers aged 70+ have the highest serious injury rate in the dataset.
                        Robert should be aware that crashes involving older drivers tend to result in more
                        severe outcomes. Avoiding night driving and adverse weather conditions where
                        possible is strongly advised.</p>
                    </div>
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
