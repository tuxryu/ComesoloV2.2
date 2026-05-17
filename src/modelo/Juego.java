/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Stack;
import memento.MementoConcreto;
import state.*;

public class Juego {
//instancia unica (singlenton)

    private static Juego instancia;
    private int contadorMovimientos = 0;

    public Tablero tablero;
    //historial de estados(memento)
    public Stack<MementoConcreto> historial = new Stack<>();
    //estado actual del juego
    public State estado;

    // Para RF11 Maximo de deshacer configurable 
    private int maxDeshacer = 5;

    private Juego() {
        tablero = new Tablero();
        estado = new JugandoState(); //inicia jugando
    }

    public static Juego getInstancia() {
        if (instancia == null) {
            instancia = new Juego();
        }
        return instancia;
    }

    // RF03- Reinicio resetear el estado actual
    public void reiniciar() {
        tablero = new Tablero();
        historial.clear();
        estado = new JugandoState();
        contadorMovimientos = 0;
    }

    public int getContadorMovimientos() {
        return contadorMovimientos;
    }

    public void incrementarMovimientos() {
        contadorMovimientos++;
    }

    // RF11 Configurar Maximo Deshacer 
    public void setMaxDeshacer(int max) {
        this.maxDeshacer = max;
        // Limitamos Historial si excede el nuevo maximo
        while (historial.size() > maxDeshacer) {
            historial.remove(0);
        }
    }

    public int getMaxdeshacer() {
        return maxDeshacer;
    }

    // Guarda el estado actual (MementoConcreto)
    public MementoConcreto guardar() {
        // copia del tablero
        Celda[][] copia = new Celda[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                // copia cada celda existente
                if (tablero.matriz[i][j] != null) {
                    copia[i][j] = new Celda(i, j, tablero.matriz[i][j].ocupada);
                }
            }
        }
        return new MementoConcreto(copia);
    }

    public Tablero getTablero() { //Devuelve el tablero
        return tablero;
    }

    public void restaurar(MementoConcreto m) {//Restaura un estado anterior
        tablero.matriz = m.estado;
    }

    // Guardar con limite de historico(RF!!)
    public void guardarConLimite() {
        MementoConcreto memento = guardar();
        historial.push(memento);
        // Mantener solo el maximo permitido
        while (historial.size() > maxDeshacer) {
            historial.remove(0);
        }

    }

    // Verificar estado del Juego (deteccion del Bloqueo)
    public void verificarEstado() {
        if (!hayMovimientos()) {
            estado = new FinState();
            estado.manejar(); // Mostrar mensaje de Fin
        } else {
            estado = new JugandoState();
        }
    }

    // RF08 - Deteccion de bloqueo : veridicar si hay movimientos disponibles 
    public boolean hayMovimientos() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (tablero.matriz[i][j] != null && tablero.matriz[i][j].ocupada) {
                    int[][] direcciones = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}, {2, 2}, {-2, -2}, {2, -2}, {-2, 2}};

                    for (int[] d : direcciones) {

                        int ni = i + d[0];    //Calcula la nueva posicion destino
                        int nj = j + d[1];
                        //Verifica que la posicion este dentro del tablero
                        if (ni >= 0 && nj >= 0 && ni < 5 && nj < 5) {
                            if (tablero.validarMovimiento(i, j, ni, nj)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    // RF!! -- Sugerir un Movimiento Valido
    public int[] sugerirMovimiento() {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (tablero.matriz[i][j] != null && tablero.matriz[i][j].ocupada) {
                    int[][] direcciones = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}, {2, 2}, {-2, -2}, {2, -2}, {-2, 2}};
                    for (int[] d : direcciones) {
                        int ni = i + d[0];
                        int nj = j + d[1];
                        if (ni >= 0 && nj >= 0 && ni < 5 && nj < 5) {
                            if (tablero.validarMovimiento(i, j, ni, nj)) {
                                return new int[]{i, j, ni, nj}; // origen y destino
                            }
                        }
                    }
                }
            }
        }
        return null; // No hay movimientos disponibles
    }

    // ContarPiezas restantes para puntuacion 
    public int ContarPiezas() {
        int cuenta = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                if (tablero.matriz[i][j] != null && tablero.matriz[i][j].ocupada) {
                    cuenta++;
                }
            }

        }
        return cuenta;
    }

}
