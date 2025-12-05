package utils;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;

public class ResourceDataReader {
    private Map<String, Map<String, Map<String, String>>> data;
    private String environment;

    public ResourceDataReader() {
        this.environment = System.getProperty("env");

        try {
            if (environment == null) {
                environment = "staging";
            }

            String path = "config/resources/data.yaml";

            LoaderOptions loaderOptions = new LoaderOptions();
            Yaml yaml = new Yaml(new Constructor(loaderOptions));

            try (InputStream input = new FileInputStream(path)) {
                data = yaml.load(input);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getUserData(String key) {
        if (data != null && data.containsKey("users") && data.get("users").containsKey(environment)) {
            Map<String, String> userData = data.get("users").get(environment);
            if (userData.containsKey(key)) {
                return userData.get(key);
            } else {
                throw new RuntimeException("Key '" + key + "' not found in user data.");
            }
        } else {
            throw new RuntimeException("Environment '" + environment + "' not found in user data.");
        }
    }

    public String getCardData(String key) {
        if (data != null && data.containsKey("cards") && data.get("cards").containsKey(environment)) {
            Map<String, String> cardDetails = data.get("cards").get(environment);
            if (cardDetails.containsKey(key)) {
                return cardDetails.get(key);
            } else {
                throw new RuntimeException("Card detail '" + key + "' not found.");
            }
        } else {
            throw new RuntimeException("Environment '" + environment + "' not found in card data.");
        }
    }

    public String getTestData(String key) {
        if (data != null && data.containsKey("testData") && data.get("testData").containsKey(environment)) {
            Map<String, String> cardDetails = data.get("testData").get(environment);
            if (cardDetails.containsKey(key)) {
                return cardDetails.get(key);
            } else {
                throw new RuntimeException("testData detail '" + key + "' not found.");
            }
        } else {
            throw new RuntimeException("Environment '" + environment + "' not found in testData data.");
        }
    }
}
