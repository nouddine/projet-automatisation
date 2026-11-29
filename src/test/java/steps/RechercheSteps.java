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
import org.openqa.selenium.StaleElementReferenceException;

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
        for (int tentative = 0; tentative < 3; tentative++) {
            try {
                WebElement champRecherche = wait.until(
                    ExpectedConditions.elementToBeClickable(By.name("search"))
                );
                champRecherche.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
                champRecherche.sendKeys(mot);
                champRecherche.sendKeys(Keys.ENTER);
                return;
            } catch (StaleElementReferenceException e) {
                // Wikipedia a remplace le champ dynamiquement, on reessaie aussitot
            }
        }
    }

    @When("Je recherche le mot {string}")
    public void rechercherMot(String mot) {
        for (int tentative = 0; tentative < 3; tentative++) {
            try {
                WebElement champRecherche = wait.until(
                    ExpectedConditions.elementToBeClickable(By.name("search"))
                );
                champRecherche.sendKeys(mot);
                champRecherche.sendKeys(Keys.ENTER);
                return;
            } catch (StaleElementReferenceException e) {
                // Wikipedia a remplace le champ dynamiquement, on reessaie aussitot
            }
        }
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
