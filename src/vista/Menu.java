package vista;

import modelo.ListaDivisas;

import java.util.Map;

public class Menu {
    public static void bienvenida() {
        System.out.println("***********************************************************");
        System.out.println("Bienvenido al conversor de monedas");
        System.out.println("Eliga entre nuestras divisas disponibles");
        for (Map.Entry<String, String> entry : ListaDivisas.obtenerDivisasDisponibles().entrySet()) {
            System.out.println("- " + entry.getKey() + " = " + entry.getValue());
        }
        System.out.println("***********************************************************");
    }
}
