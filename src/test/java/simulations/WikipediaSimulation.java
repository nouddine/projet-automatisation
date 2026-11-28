package simulations;


import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import java.time.Duration;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class WikipediaSimulation extends Simulation 
{

    // 1. Configuration HTTP (Cible : Wikipedia FR)
    HttpProtocolBuilder httpProtocol = http        
        .baseUrl("https://fr.wikipedia.org")
        .acceptHeader("text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
        .userAgentHeader("Gatling-QA-Performance-Test");

    // 2. Scénario utilisateur (Consulter l'accueil puis l'article Selenium)
    ScenarioBuilder scn = scenario("Test de Charge - Consultation Wikipedia")
        .exec(
            http("Page d'accueil Wikipedia")
                .get("/wiki/Wikip%C3%A9dia:Accueil_principal")
                .check(status().is(200))
        )
        .pause(Duration.ofSeconds(1))
        .exec(
            http("Recherche article Selenium")
                .get("/wiki/S%C3%A9l%C3%A9nium")
                .check(status().is(200))
        );

    // 3. Profil d'injection de charge (5 utilisateurs virtuels sur 5 secondes + critères de réussite SLA)
    {
        setUp(
            scn.injectOpen(rampUsers(5).during(Duration.ofSeconds(5)))
        )
        .protocols(httpProtocol)
        .assertions(
            global().responseTime().max().lt(5000),
            global().successfulRequests().percent().is(100.0)
        );
    }
}
