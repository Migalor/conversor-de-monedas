package key;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApiKey {
    private static final String configuracion = "config.properties";
    private static Properties properties = new Properties();


    static {
        try (InputStream input = ApiKey.class.getClassLoader().getResourceAsStream(configuracion)) {
            if (input == null) {
                System.out.println("No se encontró el archivo " + configuracion);
            }
            else {
                properties.load(input);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de configuración: " + e.getMessage());
        }
    }

    public static String getApiKey() {
        return properties.getProperty("api.key");
    }
}