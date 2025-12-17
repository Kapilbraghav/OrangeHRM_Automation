package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    // This method loads config.properties and returns Properties object
    public static Properties getProperties() {

        if (prop == null) {
            try {
                prop = new Properties();

                FileInputStream fis = new FileInputStream(
                        System.getProperty("user.dir") +
                                "/src/test/resources/config.properties"
                );

                prop.load(fis);

            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to load config.properties file");
            }
        }
        return prop;
    }
}
