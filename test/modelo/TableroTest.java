/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package modelo;

import org.junit.Test;
import static org.junit.Assert.*;

public class TableroTest {
   //RF02 (Hueco inicial)
    @Test
    public void testInicializarHueco() {
         //Crea un nuevo tablero (estado inicial del juego)
        Tablero t = new Tablero();
//Indica que la posicion (2,2) debe ser el hueco vacio
        t.inicializarHueco(2, 2);
 //Verifica que esa celda no este ocupada (false = vacio)
        assertFalse(t.matriz[2][2].ocupada);
    }
//RF05 (Movimiento valido)
@Test
public void testValidarMovimientoValido() {
    Tablero t = new Tablero();
    
    // Dejar vacio el destino(2,0)
    t.inicializarHueco(2, 0);  
    
    // Ahora (2,0)esta vacuo, (2,1) tiene pieza, (2,2) tiene pieza
    
    // Intentar mover de (2,2) a (2,0)
    boolean result = t.validarMovimiento(2, 2, 2, 0);
    
    // Verificar que el movimiento es valido
    assertTrue(result);
}
//Movimiento invalido
    @Test
    public void testValidarMovimientoInvalido() {
        Tablero t = new Tablero();
//Intenta un movimiento invalido (muy lejano o fuera de regla)
        boolean result = t.validarMovimiento(0, 0, 4, 4);
 //Verifica que el sistema lo rechace
        assertFalse(result);
    }

    @Test
    public void testMover() {
        Tablero t = new Tablero();
// Primero movemos el hueco a (2,0) para crear un movimiento valido
        t.inicializarHueco(2, 0);
// Mover de (2,2) a (2,0) saltando sobre el hueco (2,1)
        t.mover(2, 2, 2, 0);

    //Verifica que el origen quedo vacio
        assertFalse(t.matriz[2][2].ocupada); 
    //Verifica que la pieza intermedia fue eliminada
        assertFalse(t.matriz[2][1].ocupada);
        
        //Verifica que el destino ahora tiene una pieza
        assertTrue(t.matriz[2][0].ocupada);  
    }
}