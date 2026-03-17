package co.edu.poli.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Modulo {
    public static String NUMERO = generarNumeroAleatorio();
    public static final List<String> Numeros = new ArrayList<>();
    public static final List<Integer> Picas = new ArrayList<>();
    public static final List<Integer> Fijas = new ArrayList<>();

    // Método que genera un número aleatorio de 4 cifras diferentes
    public static String generarNumeroAleatorio() {
        Random random = new Random();
        StringBuilder numero = new StringBuilder();
        while (numero.length() < 4) {
            // Genera un número aleatorio entre 1 y 9 (Recordemos que el 0 no cuenta)
            int digito = random.nextInt(9) + 1; 
            // Verifica que los digitos sean únicos
            if (numero.indexOf(String.valueOf(digito)) == -1) {
                numero.append(digito);
            }
        }
        return numero.toString();
    }

    // Método que compara el número ingresado por el usuario con el generado aleatoriamente
    public static String compararNumeros(String numeroUsuario) {
        int fijas = 0;
        int picas = 0;

        for (int i = 0; i < 4; i++) {
            char digitoUsuario = numeroUsuario.charAt(i);
            char digitoAleatorio = NUMERO.charAt(i);

            if (digitoUsuario == digitoAleatorio) {
                fijas++;
            } else if (NUMERO.indexOf(digitoUsuario) != -1) {
                picas++;
            }
        }

        Numeros.add(numeroUsuario);
        Picas.add(picas);
        Fijas.add(fijas);

        return "Fijas: " + fijas + ", Picas: " + picas;
    }

    public static List<String> getNumeros() {
        return Numeros;
    }

    public static List<Integer> getPicas() {
        return Picas;
    }

    public static List<Integer> getFijas() {
        return Fijas;
    }
}


