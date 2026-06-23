package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;


/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {

        // db
        JDBCConnection jdbc = new JDBCConnection();
        int totalAccidents = jdbc.getTotalAccidents();
        int totalPeopleInjured = jdbc.getTotalPeopleInjured();
        String mostCommonLighting = jdbc.getMostCommonLightingCondition();
        String mostCommonRoadSurface = jdbc.getMostCommonRoadSurfaceCondition();


        // Create a simple HTML webpage in a String
        String html = "<html>";

        html = html + "</head>";
        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<title>SafeRoads Victoria</title>";
        html = html + "</head>";

         // Add the body
        html = html + "<body>";

        // navbar
        html = html + """
            <div class='topnav'>
                <a href='/'>SafeRoads Victoria</a>
                <a href='2X'>Crash Condition Analysis</a>
                <a href='3A'>High Risk Discovery</a>
                <a href='1B'>Our Mission</a>
                <a href='2B'>Accident Information</a>
                <a href='3B'>Discover Trends</a>
            </div>
        """;    

        html = html + """
            <div class='hero'>
                <h1>Understanding Road Risks in Victoria</h1>
                <p>Explore how weather, lighting, and road surface conditions contribute to road incidents.</p>
                <a class='button' href='2X'>Explore Crash Data</a>
            </div>
        """;

        html = html + """
            <div class='content'>
                <h2>Road Safety at a Glance</h2>
                <p>Key insights from Victorian road incident data.</p>

            <div class='card-container'>
        """;
            html = html + "<div class='fact-card'>";
            html = html + "<h3>Total Accidents</h3>";
            html = html + "<p>" + totalAccidents + "</p>";
            html = html + "</div>";

            html = html + "<div class='fact-card'>";
            html = html + "<h3>Total People Injured</h3>";
            html = html + "<p>" + totalPeopleInjured + "</p>";
            html = html + "</div>";


            html = html + "<div class='fact-card'>";
            html = html + "<h3>Most Common Lighting Condition</h3>";
            html = html + "<p>" + mostCommonLighting + "</p>";
            html = html + "</div>";


            html = html + "<div class='fact-card'>";
            html = html + "<h3>Most Common Road Surface Condition</h3>";
            html = html + "<p>" + mostCommonRoadSurface + "</p>";
            html = html + "</div>";


            html = html + """
            
            </div>

            <div class='why-section'>
                <h2>Why This Matters</h2>
                <p>Environmental conditions can affect visibility, stopping distance, and driver confidence. For learner drivers, understanding these risks can support safer decisions on Victorian roads.</p>
            </div>
            </div>
        """;

        html = html + """
            <div class='footer'>
                <p><strong>SafeRoads Victoria</strong></p>
                <p>Team Members: Rikhil Chandra s4164704 and Steve s4246395</p>
            </div>
        """;

        
      

       


    

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";


        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}
