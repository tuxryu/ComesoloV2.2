/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package modelo;
import memento.MementoConcreto;
import org.junit.Test;
import static org.junit.Assert.*;

public class JuegoTest {

    @Test
    public void testGetInstancia() { //verifica el patron singleton
        //Obtiene las instancias del juego
        Juego j1 = Juego.getInstancia();
        Juego j2 = Juego.getInstancia();
//Verifica que ambas referencias apunten al MISMO objeto
        // (esto confirma que el patron Singleton funciona)
        assertSame(j1, j2); 
    }
    @Test
    public void testGuardarYRestaurar() {
        
    // Verifica guardar y restaurar estado (MementoConcreto)
        Juego juego = Juego.getInstancia();
        MementoConcreto m = juego.guardar();//Guarda el estado actual del tablero,hacer uan foto
        juego.tablero.inicializarHueco(0, 0); //Modifica el tablero (cambia el hueco)
        juego.restaurar(m);  //Restaurar el estado guardado anteriormente
        assertTrue(juego.tablero.matriz[0][0].ocupada);  //Verifica que la posicion (0,0) volvio a estar ocupada
    }

    @Test
    public void testGetTablero() {
        Juego juego = Juego.getInstancia();
       //obtener el juego
        assertNotNull(juego.getTablero()); //verifica que getTablero no devuelva null
    }

    @Test
    public void testHayMovimientos() {
        Juego juego = Juego.getInstancia();
// Preguntar si hay movimientos posibles
        boolean result = juego.hayMovimientos();  //Llama al metodo que verifica movimientos posibles

        assertTrue(result);     //verifica que si hay movimientos
    }
}