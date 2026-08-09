//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       ConfigurationManager config1 = ConfigurationManager.getConfigurationManager();
       System.out.println(config1.getKey("api.url"));
       ConfigurationManager config2 = ConfigurationManager.getConfigurationManager();
        System.out.println(config1.getKey("ap.user"));
    }
}