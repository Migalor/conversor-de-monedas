package principal;

import excepciones.CantidadInvalidaException;
import excepciones.DivisaNoDisponibleException;
import servicio.ConsultarDivisa;
import modelo.Divisa;
import modelo.ListaDivisas;
import vista.Menu;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultarDivisa consulta = new ConsultarDivisa();

        Menu.bienvenida();

        try {

            System.out.println("Escriba divisa de origen (EJ: USD)");
            String divisaOrigen = lectura.nextLine().toUpperCase();
            if (!ListaDivisas.valido(divisaOrigen)) {
                throw new DivisaNoDisponibleException("modelo.Divisa origen no disponible");
            }

            System.out.println("Escriba divisa destino (EJ: EUR)");
            String divisaDestino = lectura.nextLine().toUpperCase();
            if (!ListaDivisas.valido(divisaDestino)) {
                throw new DivisaNoDisponibleException("modelo.Divisa destino no disponible");
            }

            System.out.println("Escriba cantidad que desea convertir");
            double cantidad;
        try {
           cantidad = Double.parseDouble(lectura.nextLine());
        }catch (NumberFormatException e){
            throw new CantidadInvalidaException("Cantidad no valida");
        }


            Divisa resultado = consulta.consultaDivisa(divisaOrigen, divisaDestino, cantidad);

            System.out.printf("%.2f %s = %.2f %s%n",
                    cantidad, resultado.base_code(),
                    resultado.conversion_result(),
                    resultado.target_code());

        }catch (DivisaNoDisponibleException | CantidadInvalidaException e) {
            System.out.println("Error:" + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Error general: " + e.getMessage());
        }

    }
}
