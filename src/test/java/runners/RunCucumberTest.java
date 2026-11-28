package runners;



import io.cucumber.core.cli.Main;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RunCucumberTest {

    @Test
    public void lancerScenariosCucumber() 
    {
        String[] arguments = 
        {
            "--glue", "steps",
            "--plugin", "pretty",
            "src/test/resources/features"
        };
        
        byte exitStatus = Main.run(arguments, Thread.currentThread().getContextClassLoader());
        assertEquals(0, exitStatus, "Un ou plusieurs scénarios Cucumber ont échoué");
    }
}
