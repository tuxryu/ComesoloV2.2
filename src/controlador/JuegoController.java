/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import basedatos.BaseDatosHelper;
import modelo.Juego;

public class JuegoController {
    //se obtiene la unica instancia del juego (singlenton)

    private Juego juego = Juego.getInstancia();

    public Juego getJuego() { //permite a la vista acceder al modelo
        return juego;
    }
//RF02 

    public void inicializarHueco(int f, int c) {
        juego.tablero.inicializarHueco(f, c); //delega al modelo la logica del tablero
    }
// RF03 - Rreinicar Juego

    public void reiniciar() {
        juego.reiniciar();
    }

// se ejecuta el movimiento
    public boolean mover(int f1, int c1, int f2, int c2) {
//evita mover a la misma posicion
        if (f1 == f2 && c1 == c2) {
            return false;
        }
//RF5 valida si el movimiento es legal
        if (juego.tablero.validarMovimiento(f1, c1, f2, c2)) {

//=======================================================================================
            juego.guardarConLimite();

//guarda estado actual en memento
            //juego.historial.push(juego.guardar());
//se ejecuta el movimiento en el tablero
            juego.getTablero().mover(f1, c1, f2, c2);
            juego.incrementarMovimientos();
//verifica si el juego termino(state)
            juego.verificarEstado();

            return true; //movimeinto exitoso
        }
        return false; //movimiento invalido
    }
    public int getContadorMovimientos() {
    return juego.getContadorMovimientos();
}
//permite deshacer el ultimo movimiento
    //RF02 deshacer (Undo)

    public boolean deshacer() {
        if (!juego.historial.isEmpty()) {
            //restaurar el ultimo estado guardado
            juego.restaurar(juego.historial.pop());
            juego.verificarEstado();
            return true;
        }
        return false;
    }

    //RF11: configurar maximo de deshacer 
    public void setMaxDeshacer(int max) {
        juego.setMaxDeshacer(max);
    }

    // RF!! Sugerir Movimientos 
    public int[] sugerirMovimiento() {
        return juego.sugerirMovimiento();
    }

    // Obtener puntuacion actual (piezas restantes)
    public int getPuntuacion() {
        return juego.ContarPiezas();
    }
    //Verificar si el juego termino

    public boolean isJuegoTerminado() {
        return !juego.hayMovimientos();
    }
    private BaseDatosHelper dbHelper = new BaseDatosHelper();

    public java.util.List<String[]> obtenerTodosLosPuntajes() {
        return dbHelper.obtenerTodosLosPuntajes();
    }
}
