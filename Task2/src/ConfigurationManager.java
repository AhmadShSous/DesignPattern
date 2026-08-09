import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationManager {
    private static ConfigurationManager configurationManager ;
    private Properties properties;
    private static final Object lock = new Object();

    private ConfigurationManager() {
        properties = new Properties();
        try (FileInputStream input = new FileInputStream("config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();

        }
    }
    public static ConfigurationManager getConfigurationManager() {

        if(configurationManager == null) {
            synchronized (lock) {
                if (configurationManager == null) {
                    configurationManager = new ConfigurationManager();
                }
            }
        }
            return  configurationManager;

    }
    public String getKey(String key){
        return  properties.getProperty(key);
    }
}