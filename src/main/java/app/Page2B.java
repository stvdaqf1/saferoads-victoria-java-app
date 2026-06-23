package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class Page2B implements Handler {

    public static final String URL = "2B";

    @Override
    public void handle(Context context) throws Exception {

        JDBCConnection jdbc = new JDBCConnection();

        String lighting  = context.queryParam("lighting");
        String weather   = context.queryParam("weather");
        String ageGroup  = context.queryParam("ageGroup");

        int fatalities      = jdbc.getFilteredFatalities(lighting, weather, ageGroup);
        int hospitalised    = jdbc.getFilteredHospitalised(lighting, weather, ageGroup);
        int ejected         = jdbc.getFilteredEjected(lighting, weather, ageGroup);
        String[][] injuryRows = jdbc.getFilteredInjurySummary(lighting, weather, ageGroup);

        int seriousInjuries = 0;
        int minorInjuries   = 0;
        for (String[] row : injuryRows) {
            if (row[0].equals("Serious injury")) seriousInjuries = Integer.parseInt(row[1]);
            if (row[0].equals("Other injury"))   minorInjuries   = Integer.parseInt(row[1]);
        }

        String selectedFilters = "Weather: " + getWeatherLabel(weather)
            + " | Lighting: " + getLightingLabel(lighting)
            + " | Age Group: " + (ageGroup == null || ageGroup.equals("") ? "All Ages" : ageGroup);

        String html = "<html>";

        html += "<head>";
        html += "<title>Accident Information - SafeRoads Victoria</title>";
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
                <h1>Accident Information</h1>
                <p>Explore injury outcomes and hospitalisation patterns across different driving conditions and age groups.</p>
            </div>

            <div class='content'>
                <div class='filter-panel'>
                    <h2>Filter</h2>

                    <form action='2B' method='get'>
                        <label for='weather'>Weather Conditions</label>
                        <select id='weather' name='weather'>
        """;

        html += option("", "All Conditions", weather);
        html += option("1", "Clear", weather);
        html += option("2", "Raining", weather);
        html += option("3", "Snowing", weather);
        html += option("4", "Fog", weather);
        html += option("7", "Strong winds", weather);
        html += option("9", "Not known", weather);

        html += """
                        </select>

                        <label for='lighting'>Lighting Conditions</label>
                        <select id='lighting' name='lighting'>
        """;

        html += option("", "All Conditions", lighting);
        html += option("1", "Day", lighting);
        html += option("2", "Dusk/Dawn", lighting);
        html += option("3", "Dark street lights on", lighting);
        html += option("4", "Dark street lights off", lighting);
        html += option("5", "Dark no street lights", lighting);
        html += option("9", "Unknown", lighting);

        html += """
                        </select>

                        <label for='ageGroup'>Age Group</label>
                        <select id='ageGroup' name='ageGroup'>
        """;

        html += option("", "All Ages", ageGroup);
        html += option("16-17", "16-17", ageGroup);
        html += option("18-21", "18-21", ageGroup);
        html += option("22-25", "22-25", ageGroup);
        html += option("26-29", "26-29", ageGroup);
        html += option("30-39", "30-39", ageGroup);
        html += option("40-49", "40-49", ageGroup);
        html += option("50-59", "50-59", ageGroup);
        html += option("60-64", "60-64", ageGroup);
        html += option("65-69", "65-69", ageGroup);
        html += option("70+",   "70+",   ageGroup);

        html += """
                        </select>

                        <button class='button' type='submit'>Apply Filters</button>
                    </form>
                </div>
        """;

        html += """
            <div class='applied-filters'>
                <strong>Applied Filters:</strong>
        """;

        html += "<p>" + selectedFilters + "</p>";

        html += "</div>";

        html += "<h2>Summary Statistics</h2>";

        html += "<div class='card-container'>";

        html += "<div class='fact-card'>";
        html += "<h3>Hospitalised Individuals</h3>";
        html += "<p>" + hospitalised + "</p>";
        html += "<small>Taken to hospital</small>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Serious Injuries</h3>";
        html += "<p>" + seriousInjuries + "</p>";
        html += "<small>Within filtered accidents</small>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Fatalities</h3>";
        html += "<p>" + fatalities + "</p>";
        html += "<small>Within filtered accidents</small>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Minor Injuries</h3>";
        html += "<p>" + minorInjuries + "</p>";
        html += "<small>Within filtered accidents</small>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Ejected From Vehicle</h3>";
        html += "<p>" + ejected + "</p>";
        html += "<small>Fully or partially ejected</small>";
        html += "</div>";

        html += "</div>";

        html += """
                <div class='why-section'>
                    <h2>Injury Severity Breakdown</h2>
                    <table>
                        <tr>
                            <th>Injury Level</th>
                            <th>Total People</th>
                            <th>Hospitalised</th>
                            <th>Ejected</th>
                        </tr>
        """;

        for (String[] row : injuryRows) {
            html += "<tr>";
            html += "<td>" + row[0] + "</td>";
            html += "<td>" + row[1] + "</td>";
            html += "<td>" + row[2] + "</td>";
            html += "<td>" + row[3] + "</td>";
            html += "</tr>";
        }

        html += """
                    </table>
                </div>
        """;

        html += """
                <div class='why-section'>
                    <h2>Key Insights</h2>
        """;

        html += "<p>" + buildInsight(fatalities, seriousInjuries, hospitalised, ejected, lighting, weather, ageGroup) + "</p>";

        html += """
                </div>

                <div class='why-section'>
                    <h2>Recommendations for Users</h2>
        """;

        html += "<p>" + buildRecommendation(lighting, weather, ageGroup) + "</p>";

        html += """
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

    private String option(String value, String label, String selectedValue) {
        if (selectedValue != null && selectedValue.equals(value)) {
            return "<option value='" + value + "' selected>" + label + "</option>";
        }
        return "<option value='" + value + "'>" + label + "</option>";
    }

    private String buildInsight(int fatalities, int serious, int hospitalised, int ejected,
                                 String lighting, String weather, String ageGroup) {
        String base = "Under the selected conditions, the data shows ";
        if (fatalities > 0) {
            base += fatalities + " fatalities and " + serious + " serious injuries recorded. ";
        } else {
            base += serious + " serious injuries recorded. ";
        }
        if (hospitalised > 0) {
            base += hospitalised + " individuals were taken to hospital. ";
        }
        if (ejected > 0) {
            base += ejected + " people were ejected or partially ejected from their vehicle. ";
        }
        if (lighting != null && (lighting.equals("4") || lighting.equals("5"))) {
            base += "Dark conditions without street lighting are associated with higher severity outcomes.";
        } else if (weather != null && weather.equals("2")) {
            base += "Rainy conditions are linked to increased injury severity across all age groups.";
        } else {
            base += "Use the filters above to explore how different conditions affect injury outcomes.";
        }
        return base;
    }

    private String buildRecommendation(String lighting, String weather, String ageGroup) {
        if (ageGroup != null && (ageGroup.equals("16-17") || ageGroup.equals("18-21"))) {
            return "Young drivers (16-21) face heightened risks due to limited experience. "
                 + "Always wear a seatbelt, avoid distractions, and reduce speed in poor conditions. "
                 + "If driving at night or in rain, allow extra following distance and keep headlights on.";
        }
        if (ageGroup != null && (ageGroup.equals("65-69") || ageGroup.equals("70+"))) {
            return "Older drivers should be aware that reaction times may be slower and injury severity "
                 + "can be higher. Avoid driving during night time or severe weather where possible. "
                 + "Regular vision and medical checks are strongly recommended.";
        }
        if (lighting != null && (lighting.equals("4") || lighting.equals("5"))) {
            return "Driving in dark conditions without street lighting significantly increases injury risk. "
                 + "Ensure headlights are functioning properly and reduce speed. "
                 + "Avoid unfamiliar roads at night where possible.";
        }
        if (weather != null && weather.equals("2")) {
            return "Wet weather reduces road grip and visibility. "
                 + "Increase following distance, slow down, and avoid sudden braking or steering. "
                 + "Pull over safely if conditions become too dangerous.";
        }
        return "Stay aware of the conditions around you. Adjust your speed and following distance "
             + "based on weather, lighting, and road surface. Always wear your seatbelt and avoid "
             + "distractions, small adjustments in behaviour can significantly reduce injury risk.";
    }

    private String getWeatherLabel(String value) {
        if (value == null || value.equals("")) return "All Conditions";
        if (value.equals("1")) return "Clear";
        if (value.equals("2")) return "Raining";
        if (value.equals("3")) return "Snowing";
        if (value.equals("4")) return "Fog";
        if (value.equals("7")) return "Strong winds";
        if (value.equals("9")) return "Not known";
        return value;
    }

    private String getLightingLabel(String value) {
        if (value == null || value.equals("")) return "All Conditions";
        if (value.equals("1")) return "Day";
        if (value.equals("2")) return "Dusk/Dawn";
        if (value.equals("3")) return "Dark street lights on";
        if (value.equals("4")) return "Dark street lights off";
        if (value.equals("5")) return "Dark no street lights";
        if (value.equals("9")) return "Unknown";
        return value;
    }
}
