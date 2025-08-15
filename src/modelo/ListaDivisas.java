package modelo;

import java.util.LinkedHashMap;
import java.util.Map;

public class ListaDivisas {
    private static final Map<String, String> DivisasDisponibles = new LinkedHashMap<>();

    static {
        DivisasDisponibles.put("ARS", "Peso Argentino");
        DivisasDisponibles.put("BOB", "Boliviano boliviano");
        DivisasDisponibles.put("BRL", "Real brasileño");
        DivisasDisponibles.put("CLP", "Peso chileno");
        DivisasDisponibles.put("COP", "Peso colombiano");
        DivisasDisponibles.put("USD", "Dólar estadounidense");
        DivisasDisponibles.put("EUR", "Euro");
        DivisasDisponibles.put("PEN", "Sol peruano");
    }

    public static boolean valido(String permitido) {
        return DivisasDisponibles.containsKey(permitido);
    }

    public static Map<String, String> obtenerDivisasDisponibles() {
        return DivisasDisponibles;
    }
}