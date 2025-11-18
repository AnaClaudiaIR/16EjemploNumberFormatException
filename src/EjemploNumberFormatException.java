//Number Exeption viene incluido en java --> utilizar el try-catch

import java.util.InputMismatchException;
import java.util.Scanner;

public class EjemploNumberFormatException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        String mensaje; //Usar un string para que pille cualquier cosa tecleada
        boolean valido = false; //Boolean para control

        do {
            System.out.println("Introduce el numero entero: ");

            //Se coge la entrada como String --> Para hacer la conversión a Int
            mensaje = scanner.nextLine();
            try {
                //Convertir el mensaje a String --> Si funciona es porque es un número --> Se marca válido como true
                numero = Integer.parseInt(mensaje);
                valido = true;
                System.out.println("El número introducido es: " + numero);
            } catch (NumberFormatException e) {
                //Si la conversión falla --> Lanzar el error
                System.err.println("El dato introducido no es válido.");
            }
        } while(!valido); //Mientras válido sea false --> el bucle se repite

        scanner.close();
    }
}
