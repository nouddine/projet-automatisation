package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RechercheSteps {

    WebDriver driver;

    @Given("Je suis sur la page d'accueil de Wikipedia")
    public void ouvrirWikipedia() 
    {
        // Selenium 4 télécharge et lance automatiquement ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://wikipedia.org");
    }

    @When("Je recherche le mot {string}")
    public void rechercherMot(String mot)
    {
        driver.findElement(By.name("search")).sendKeys(mot + Keys.ENTER);
    }

    @Then("Le titre de la page contient {string}")
    public void verifierTitre(String motAttendu) 
    {
        String titreActuel = driver.getTitle();
        assertTrue(titreActuel.contains(motAttendu), "Titre trouvé : " + titreActuel);
        driver.quit(); // Ferme le navigateur à la fin
    }
}
