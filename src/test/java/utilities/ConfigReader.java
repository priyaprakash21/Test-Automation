package utilities;

import java.util.Properties;

public class ConfigReader {

    Properties prop;

    public String getProperty(String key) {

        return prop.getProperty(key);
    }
}