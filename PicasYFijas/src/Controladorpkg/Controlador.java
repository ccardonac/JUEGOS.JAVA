package Controladorpkg;

import java.util.Scanner;
import co.edu.poli.modelo.Modulo;

public class Controlador {
    public static void main(String[] args) {
        // Generar el número aleatorio inicial
        Modulo.NUMERO = Modulo.generarNumeroAleatorio();
        System.out.println("¡Bienvenido al juego de Picas y Fijas!");
        // Mostrar el número generado para propósitos de depuración (puedes comentarlo en producción)
        System.out.println("Número generado: " + Modulo.NUMERO); //Poner en comentario antes de enviar, solo para pruebas

        Scanner scanner = new Scanner(System.in);
        boolean juegoActivo = true;

        while (juegoActivo) {
            System.out.print("Ingrese un número: ");
            String numeroUsuario = scanner.nextLine();

            // Valida la entrada del jugador
            if (!esEntradaValida(numeroUsuario)) {
                System.out.println("Entrada inválida. Asegúrese de ingresar un número de 4 dígitos únicos.");
                continue;
            }

            // Comparar números y mostrar resultado
            String resultado = Modulo.compararNumeros(numeroUsuario);
            System.out.println(resultado);

            // Verificar si el usuario ganó
            if (resultado.equals("Fijas: 4, Picas: 0")) {
                System.out.println("¡Felicidades! Has adivinado el número.");
                juegoActivo = false;
            }
        }

        scanner.close();
    }

    private static boolean esEntradaValida(String entrada) {
        // Verifica que tenga exactamente 4 caracteres
        if (entrada.length() != 4) {
            return false;
        }

        // Verifica que todos sean dígitos del 1 al 9
        for (char c : entrada.toCharArray()) {
            if (c < '1' || c > '9') {
                return false;
            }
        }

        // Verifica que no haya dígitos repetidos
        for (int i = 0; i < entrada.length(); i++) {
            if (entrada.indexOf(entrada.charAt(i), i + 1) != -1) {
                return false;
            }
        }

        return true;
    }
}