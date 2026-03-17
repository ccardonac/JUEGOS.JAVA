package co.edu.poli.test;

import co.edu.poli.modelo.Modulo;
import junit.framework.TestCase;

public class ModuloTest extends TestCase {

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        // Establece un número fijo para pruebas
        Modulo.NUMERO = "8274";
        Modulo.Numeros.clear();
        Modulo.Picas.clear();
        Modulo.Fijas.clear();
    }

    public void testGenerarNumeroAleatorio() {
        String numero = Modulo.generarNumeroAleatorio();
        assertNotNull(numero);
        assertEquals(4, numero.length());
        for (char c : numero.toCharArray()) {
            assertTrue(c >= '1' && c <= '9'); // Asegura que no incluye 0
        }
        // Verifica que no hay dígitos repetidos
        for (int i = 0; i < numero.length(); i++) {
            assertEquals(-1, numero.indexOf(numero.charAt(i), i + 1));
        }
    }

    public void testCompararNumeros_4Fijas() {
        String resultado = Modulo.compararNumeros("8274");
        assertEquals("Fijas: 4, Picas: 0", resultado);
        assertEquals(1, Modulo.getNumeros().size());
        assertEquals("8274", Modulo.getNumeros().get(0));
        assertEquals((Integer) 0, Modulo.getPicas().get(0));
        assertEquals((Integer) 4, Modulo.getFijas().get(0));
    }

    public void testCompararNumeros_Parcial() {
        String resultado = Modulo.compararNumeros("8473");
        assertEquals("Fijas: 2, Picas: 1", resultado);
        assertEquals(1, Modulo.getNumeros().size());
        assertEquals("8473", Modulo.getNumeros().get(0));
        assertEquals((Integer) 1, Modulo.getPicas().get(0));
        assertEquals((Integer) 2, Modulo.getFijas().get(0));
    }

    public void testCompararNumeros_SinCoincidencias() {
        String resultado = Modulo.compararNumeros("1356");
        assertEquals("Fijas: 0, Picas: 0", resultado);
        assertEquals(1, Modulo.getNumeros().size());
        assertEquals("1356", Modulo.getNumeros().get(0));
        assertEquals((Integer) 0, Modulo.getPicas().get(0));
        assertEquals((Integer) 0, Modulo.getFijas().get(0));
    }

    public void testCompararNumeros_4Picas() {
        String resultado = Modulo.compararNumeros("4728");
        assertEquals("Fijas: 0, Picas: 4", resultado);
        assertEquals(1, Modulo.getNumeros().size());
        assertEquals("4728", Modulo.getNumeros().get(0));
        assertEquals((Integer) 4, Modulo.getPicas().get(0));
        assertEquals((Integer) 0, Modulo.getFijas().get(0));
    }
}
