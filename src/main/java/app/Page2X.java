package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class Page2X implements Handler {

    public static final String URL = "2X";

    @Override
    public void handle(Context context) throws Exception {

        JDBCConnection jdbc = new JDBCConnection();

        String lighting = context.queryParam("lighting");
        String weather = context.queryParam("weather");
        String surface = context.queryParam("surface");

        int totalAccidents = jdbc.getFilteredAccidentCount(lighting, weather, surface);
        int seriousInjuries = jdbc.getFilteredSeriousInjuries(lighting, weather, surface);
        int otherInjuries = jdbc.getFilteredOtherInjuries(lighting, weather, surface);

        String selectedFilters = "Weather: " + getWeatherLabel(weather)
        + " | Lighting: " + getLightingLabel(lighting)
        + " | Surface: " + getSurfaceLabel(surface);

        String html = "<html>";

        html += "<head>";
        html += "<title>Crash Condition Analysis</title>";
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
                <h1>Crash Condition Analysis</h1>
                <p>Explore how weather, lighting, and road surface conditions influence road incidents across Victoria.</p>
            </div>

            <div class='content'>
                <div class='filter-panel'>
                    <h2>Filter Accident Data</h2>

                    <form action='2X' method='get'>
                        <label for='weather'>Atmospheric Condition</label>
                        <select id='weather' name='weather'>
        """;

        html += option("", "All Conditions", weather);
        html += option("1", "Clear", weather);
        html += option("2", "Raining", weather);
        html += option("3", "Snowing", weather);
        html += option("4", "Fog", weather);
        html += option("5", "Smoke", weather);
        html += option("6", "Dust", weather);
        html += option("7", "Strong winds", weather);
        html += option("9", "Not known", weather);

        html += """
                        </select>

                        <label for='lighting'>Lighting Condition</label>
                        <select id='lighting' name='lighting'>
        """;

        html += option("", "All Conditions", lighting);
        html += option("1", "Day", lighting);
        html += option("2", "Dusk/Dawn", lighting);
        html += option("3", "Dark street lights on", lighting);
        html += option("4", "Dark street lights off", lighting);
        html += option("5", "Dark no street lights", lighting);
        html += option("6", "Dark street lights unknown", lighting);
        html += option("9", "Unknown", lighting);

        html += """
                        </select>

                        <label for='surface'>Road Surface</label>
                        <select id='surface' name='surface'>
        """;

        html += option("", "All Conditions", surface);
        html += option("1", "Dry", surface);
        html += option("2", "Wet", surface);
        html += option("3", "Muddy", surface);
        html += option("4", "Snowy", surface);
        html += option("5", "Icy", surface);
        html += option("9", "Unknown", surface);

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

        html += """
            </div>

            <div class='card-container'>
        """;

        html += "<div class='fact-card'>";
        html += "<h3>Total Matching Accidents</h3>";
        html += "<p>" + totalAccidents + "</p>";
        html += "<small>Based on selected conditions</small>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Serious Injuries</h3>";
        html += "<p>" + seriousInjuries + "</p>";
        html += "<small>Within filtered accidents</small>";
        html += "</div>";

        html += "<div class='fact-card'>";
        html += "<h3>Other Injuries</h3>";
        html += "<p>" + otherInjuries + "</p>";
        html += "<small>Within filtered accidents</small>";
        html += "</div>";

        html += """
            </div>
        """;    

        html += """
                </div>

                <div class='why-section'>
                    <h2>Crash Summary</h2>
                    <p>The selected filters are used to summarise accident data from the database.</p>
                </div>

                <div class='why-section'>
                    <h2>Key Insights</h2>
                    <p>Rainy conditions are associated with higher accident counts than foggy conditions. 
                    Dark road conditions show increased injury rates compared to daylight conditions.</p>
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

    private String getWeatherLabel(String value) {
        if (value == null || value.equals("")) return "All Conditions";
        if (value.equals("1")) return "Clear";
        if (value.equals("2")) return "Raining";
        if (value.equals("3")) return "Snowing";
        if (value.equals("4")) return "Fog";
        if (value.equals("5")) return "Smoke";
        if (value.equals("6")) return "Dust";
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
        if (value.equals("6")) return "Dark street lights unknown";
        if (value.equals("9")) return "Unknown";
        return value;
    }

    private String getSurfaceLabel(String value) {
        if (value == null || value.equals("")) return "All Conditions";
        if (value.equals("1")) return "Dry";
        if (value.equals("2")) return "Wet";
        if (value.equals("3")) return "Muddy";
        if (value.equals("4")) return "Snowy";
        if (value.equals("5")) return "Icy";
        if (value.equals("9")) return "Unknown";
        return value;
    }
}