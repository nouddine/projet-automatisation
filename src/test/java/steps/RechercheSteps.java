package steps;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RechercheSteps {
    WebDriver driver;
    WebDriverWait wait;

    @Given("Je suis sur la page d'accueil de Wikipedia")
    public void ouvrirWikipedia() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));       
        driver.get("https://fr.wikipedia.org");
    }

    
    @When("Je recherche le mot {string}")
    public void rechercherMot(String mot) {
        WebElement champRecherche = wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(By.name("search"))
            )
        );
        champRecherche.clear();
        champRecherche.sendKeys(mot);
        champRecherche.sendKeys(Keys.ENTER);
    } 
    

    @Then("Le titre de la page contient {string}")
    public void verifierTitre(String motAttendu) {
        wait.until(ExpectedConditions.titleContains(motAttendu));
        String titreActuel = driver.getTitle();
        assertTrue(titreActuel.contains(motAttendu), "Titre trouvé : " + titreActuel);
    }

    @After
    public void fermerNavigateur() {
        if (driver != null) {
            driver.quit();
        }
    }
}
