package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class Page1B implements Handler {

    public static final String URL = "1B";

    @Override
    public void handle(Context context) throws Exception {

        String html = "<html>";

        html += "<head>";
        html += "<title>Our Mission - SafeRoads Victoria</title>";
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
                <h1>Our Mission</h1>
                <p>Understanding why SafeRoads Victoria exists and who it is designed to help.</p>
            </div>

            <div class='content'>
        """;

        html += """
            <div class='card-container'>
                <div class='fact-card'>
                    <h3>&#127919; Our Mission</h3>
                    <p>SafeRoads Victoria is a data-driven web application that helps everyday Victorians
                    understand the environmental factors behind road accidents. We transform complex
                    crash data into clear, accessible insights, empowering drivers of all experience
                    levels to make safer decisions on the road.</p>
                </div>

                <div class='fact-card'>
                    <h3>&#128204; How We Can Help You</h3>
                    <p>Use our <strong>Crash Condition Analysis</strong> tool to filter accidents by weather,
                    lighting, and road surface. Explore the <strong>Accident Information</strong> page to
                    understand injury patterns by age group. Visit <strong>Discover Trends</strong>
                    to uncover which conditions are statistically the most dangerous.</p>
                </div>
            </div>
        """;

        html += """
            <div class='why-section'>
                <h2>What Our Users Say</h2>
                <p>SafeRoads Victoria is built around the needs of two key user groups.</p>
            </div>
        """;

        html += """
            <div class='card-container'>
                <div class='fact-card'>
                    <div style='font-size:2rem; color:#666;'>&#10077;</div>
                    <p><em>"I get really nervous driving at night or in the rain. I wish I could see
                    clearly which conditions are the most dangerous so I can be more prepared
                    and know when to be extra careful."</em></p>
                    <br>
                    <strong>Emily, 18</strong><br>
                    <small>Learner Driver</small>
                </div>

                <div class='fact-card'>
                    <div style='font-size:2rem; color:#666;'>&#10077;</div>
                    <p><em>"I have been driving for over 50 years but lately I have noticed it is getting
                    harder. I want to understand what risks are out there for drivers like me
                    so I can keep driving safely for as long as possible."</em></p>
                    <br>
                    <strong>Robert, 71</strong><br>
                    <small>Senior Driver</small>
                </div>
            </div>
        """;

        html += """
            <div class='why-section'>
                <h2>Addressing the Social Challenge</h2>
                <p>Despite Victoria's strong road safety record, road trauma remains a serious public health issue.
                Hundreds of fatalities and tens of thousands of crashes occur across the state each year.
                SafeRoads Victoria directly addresses this challenge by making the Department of Transport
                and Planning's validated crash data accessible and understandable to the people who need it most,
                everyday Victorian drivers.</p>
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
