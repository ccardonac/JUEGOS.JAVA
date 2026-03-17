package co.edu.poli.picasyfijas;

import co.edu.poli.modelo.Modulo;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.IntStream;

public class Interfaz extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Mostrar la pantalla de bienvenida al iniciar
        mostrarPantallaBienvenida(primaryStage);
    }

    private void mostrarPantallaBienvenida(Stage primaryStage) {
        // Configuración de la pantalla de bienvenida
        VBox vboxBienvenida = new VBox(20);
        vboxBienvenida.setStyle("-fx-background-color: #000355; -fx-alignment: center;");
        vboxBienvenida.setPadding(new javafx.geometry.Insets(20));

        //Etiqueta
        Label labelTitulo = new Label("¡BIENVENIDO A PICAS Y FIJAS!");
        labelTitulo.setFont(new Font("Arial", 24));
        labelTitulo.setTextFill(Color.WHITE);

        //Etiqueta
        Label labelClase = new Label("CLASE: PARADIGMAS DE PROGRAMACIÓN");
        labelClase.setFont(new Font("Arial", 14));
        labelClase.setTextFill(Color.WHITE);

        //Botón Inicio de Juego
        Button botonInicio = new Button("INICIAR JUEGO");
        botonInicio.setFont(new Font("Arial", 16));
        botonInicio.setOnAction(event -> mostrarPantallaJuego(primaryStage));

        //Botón para ver las reglas
        Button botonReglas = new Button("REGLAS");
        botonReglas.setFont(new Font("Arial", 16));
        botonReglas.setOnAction(event -> mostrarPantallaReglas(primaryStage));

        //Presentación de Equipo de trabajo
        Label labelSubgrupo = new Label("""
                SUBGRUPO 03:
                * SANTIAGO FORERO CRUZ
                * YERALDINE BERGAÑO REYES
                * CAMILO CARDONA CALVO
        """);
        labelSubgrupo.setFont(new Font("Arial", 15));
        labelSubgrupo.setTextFill(Color.WHITE);

        vboxBienvenida.getChildren().addAll(labelTitulo, labelClase, botonInicio, botonReglas, labelSubgrupo);

        //Configuración de Ventana de Bienvenida
        Scene sceneBienvenida = new Scene(vboxBienvenida, 600, 500);
        primaryStage.setScene(sceneBienvenida);
        primaryStage.setTitle("Picas y Fijas - Bienvenida");
        primaryStage.show();
    }

    //Ejecición del Botón Reglas - Lo que vamos a ver
    private void mostrarPantallaReglas(Stage primaryStage) {
        VBox vboxReglas = new VBox(20);
        vboxReglas.setAlignment(Pos.CENTER);
        vboxReglas.setPadding(new javafx.geometry.Insets(20));

        Label labelTitulo = new Label("REGLAS DEL JUEGO");
        labelTitulo.setFont(new Font("Arial", 20));

        Label labelReglas = new Label("""
                
                1. El número a adivinar no contiene dígitos repetidos.
                2. El número a adivinar no contiene el dígito 0.
                3. Debes ingresar un número de 4 cifras.
                4. "Picas": Los dígitos coinciden, pero no están en la posición correcta.
                5. "Fijas": Los dígitos coinciden y están en la posición correcta.
                6. Ganas cuando obtienes 4 "Fijas".
        
        """);
        
        labelReglas.setFont(new Font("Arial", 12));
        labelReglas.setWrapText(true);

        //Botón de Volver en las reglas
        Button botonVolver = new Button("Volver");
        botonVolver.setFont(new Font("Arial", 16));
        botonVolver.setOnAction(event -> mostrarPantallaBienvenida(primaryStage));

        vboxReglas.getChildren().addAll(labelTitulo, labelReglas, botonVolver);

        Scene sceneReglas = new Scene(vboxReglas, 500, 400);
        primaryStage.setScene(sceneReglas);
    }

    private void mostrarPantallaJuego(Stage primaryStage) {
        // Elementos de historial
        Label labelHistorialNumeros = new Label("HISTORIAL DE NÚMEROS:");
        TextArea textAreaNumeros = new TextArea();
        textAreaNumeros.setStyle("-fx-font-size: 15px; -fx-alignment: center;");
        textAreaNumeros.setEditable(false);

        Label labelHistorialPicas = new Label("HISTORIAL DE PICAS Y FIJAS:"); //No aparece XD
        TextArea textAreaPicas = new TextArea();
        textAreaPicas.setStyle("-fx-font-size: 15px; -fx-alignment: center;");
        textAreaPicas.setEditable(false);

        // Elementos de entrada
        Label labelEntrada = new Label("INGRESA UN NÚMERO DE 4 CIFRAS:");
        TextField textFieldEntrada = new TextField();
        textFieldEntrada.setMaxWidth(150);

        Button botonIntento = new Button("INTENTAR");

        Label labelEstado = new Label("¡COMIENZA A ADIVINAR!");
        labelEstado.setFont(new Font(18));
        labelEstado.setStyle("-fx-font-weight: bold;");

        // Botones de reinicio y salir al menú
        Button botonReiniciar = new Button("REINICIAR JUEGO");
        botonReiniciar.setFont(new Font("Arial", 14));
        botonReiniciar.setOnAction(event -> reiniciarJuego(primaryStage));

        Button botonSalir = new Button("SALIR AL MENÚ");
        botonSalir.setFont(new Font("Arial", 14));
        botonSalir.setOnAction(event -> mostrarPantallaBienvenida(primaryStage));

       
        // Contenedores principales
        HBox hboxBotones = new HBox(20, botonReiniciar, botonSalir);
        HBox hboxHistorial = new HBox(20, textAreaNumeros, textAreaPicas);
        VBox vboxIngreso = new VBox(20, labelEntrada, textFieldEntrada, botonIntento, labelEstado, hboxBotones);
        vboxIngreso.setAlignment(Pos.CENTER);
        hboxBotones.setAlignment(Pos.CENTER);


        VBox vboxJuego = new VBox(20, labelHistorialNumeros, hboxHistorial, vboxIngreso);
        vboxJuego.setPadding(new javafx.geometry.Insets(10));

        // Acción del botón Intentar
        botonIntento.setOnAction(event -> procesarIntento(textFieldEntrada, textAreaNumeros, textAreaPicas, labelEstado));
        textFieldEntrada.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode().toString().equals("ENTER")) {
                procesarIntento(textFieldEntrada, textAreaNumeros, textAreaPicas, labelEstado);
            }
        });
        
        Scene sceneJuego = new Scene(vboxJuego, 600, 400);
        primaryStage.setScene(sceneJuego);
        primaryStage.setTitle("PICAS Y FIJAS - JUEGO");
    }
    
    private void procesarIntento(TextField textFieldEntrada, TextArea textAreaNumeros, TextArea textAreaPicas, Label labelEstado) {
        String numeroUsuario = textFieldEntrada.getText();
        if (numeroUsuario.length() == 4 && numeroUsuario.matches("[1-9]+") && !tieneDigitosRepetidos(numeroUsuario)) {
            String resultado = Modulo.compararNumeros(numeroUsuario);

            List<String> numeros = Modulo.getNumeros();
            List<Integer> picas = Modulo.getPicas();
            List<Integer> fijas = Modulo.getFijas();

            textAreaNumeros.setText(String.join("\n", numeros));
            textAreaPicas.setText(
                IntStream.range(0, picas.size())
                        .mapToObj(i -> picas.get(i) + " PICAS      " + fijas.get(i) + " FIJAS")
                        .reduce("", (a, b) -> a + b + "\n")
            );

            if (resultado.contains("Fijas: 4")) {
                labelEstado.setText("¡GANASTE!");
                labelEstado.setFont(new Font("Arial", 30));
                labelEstado.setStyle("-fx-font-weight: bold;");
                labelEstado.setTextFill(Color.RED);
                textFieldEntrada.setDisable(true);
            } else {
                labelEstado.setText("SIGUE INTENTÁNDO");
                labelEstado.setTextFill(Color.BLACK);
            }

            textFieldEntrada.clear();
        } else {
            labelEstado.setText("POR FAVOR, INGRESA UN NÚMERO VÁLIDO (1-9, SIN REPETIDOS).");
        }
    }

    private boolean tieneDigitosRepetidos(String numero) {
        for (int i = 0; i < numero.length(); i++) {
            if (numero.indexOf(numero.charAt(i)) != i) {
                return true;
            }
        }
        return false;
    }

    private void reiniciarJuego(Stage primaryStage) {
        // Reinicia los datos del modelo
        Modulo.NUMERO = Modulo.generarNumeroAleatorio();
        Modulo.getNumeros().clear();
        Modulo.getPicas().clear();
        Modulo.getFijas().clear();

        // Redirige a la pantalla del juego
        mostrarPantallaJuego(primaryStage);
    }
}
