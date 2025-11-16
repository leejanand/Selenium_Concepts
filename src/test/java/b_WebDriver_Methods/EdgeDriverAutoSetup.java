package b_WebDriver_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class EdgeDriverAutoSetup {

    public static void main(String[] args) {
        try {
            // Step 1: Detect installed Edge version
            String edgeVersion = getEdgeVersion();
            System.out.println("Detected Microsoft Edge version: " + edgeVersion);

            // Step 2: Extract major version (e.g., 142 from 142.0.0.0)
            String majorVersion = edgeVersion.split("\\.")[0];

            // Step 3: Define local driver path
            String driverPath = "D:\\dev\\Runtime\\msedgedriver.exe";
            File driverFile = new File(driverPath);

            // Step 4: Check if driver exists
            if (!driverFile.exists()) {
                System.out.println("EdgeDriver not found locally. Please download version " + majorVersion);
                System.out.println("Download it from:");
                System.out.println("https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/");
                return;
            }

            // Step 5: Set system property and launch browser
            System.setProperty("webdriver.edge.driver", driverPath);
            WebDriver driver = new EdgeDriver();

            driver.manage().window().maximize();
            driver.get("https://www.google.com");
            System.out.println("Browser opened successfully: " + driver.getTitle());

            driver.quit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String getEdgeVersion() throws Exception {
        String version = "";
        String command = "reg query \"HKEY_CURRENT_USER\\Software\\Microsoft\\Edge\\BLBeacon\" /v version";
        Process process = Runtime.getRuntime().exec(command);
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;

        while ((line = reader.readLine()) != null) {
            if (line.contains("version")) {
                version = line.split("\\s+")[line.split("\\s+").length - 1];
            }
        }

        reader.close();
        process.waitFor();

        if (version.isEmpty()) {
            throw new RuntimeException("Unable to detect Microsoft Edge version. Please check if Edge is installed.");
        }

        return version;
    }
}

