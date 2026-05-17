/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author arian
 */
public class Tablero {

    public Celda[][] matriz = new Celda[5][5];

    public Tablero() {
        inicializar(); 
    }

    public void inicializar() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                matriz[i][j] = new Celda(i, j, true);
            }
        }
        //hueco por defecto
        matriz[2][1].ocupada = false;
    }
//RF02: define el hueco inicial
    public void inicializarHueco(int f, int c) {
            // Primero pone todas las celdas ocupadas = true
        for (Celda[] fila : matriz) {
            for (Celda celda : fila) {
                if (celda != null) celda.ocupada = true;
            }
        }
          // deja vacio el seleccionado
        matriz[f][c].ocupada = false;
    }
//RF05: valida si el movimiento es correcto
public boolean validarMovimiento(int f1, int c1, int f2, int c2) {
//posiciones invalidas
    if (matriz[f1][c1] == null || matriz[f2][c2] == null)
        return false;
//destino ocupado
    if (matriz[f2][c2].ocupada)
        return false;

    int df = f2 - f1;
    int dc = c2 - c1;
   //direcciones validas
    int[][] dirs = {
    {2,0}, {-2,0},   // vertical
    {0,2}, {0,-2},   // horizontal
    {2,2}, {-2,-2}   // diagonales válidas
};

    boolean valido = false;
 // verifica direccion
    for (int[] d : dirs) {
        if (df == d[0] && dc == d[1]) {
            valido = true;
            break;
        }
    }

    if (!valido) return false;

    int midF = (f1 + f2) / 2;
    int midC = (c1 + c2) / 2;

    if (matriz[midF][midC] == null)
        return false;
      //origen y medio deben tener pieza
    return matriz[f1][c1].ocupada &&
           matriz[midF][midC].ocupada;
}
 //Ejecuta el movimiento
public void mover(int f1, int c1, int f2, int c2) {

    int midF = (f1 + f2) / 2;
    int midC = (c1 + c2) / 2;

    matriz[f1][c1].ocupada = false;
    matriz[midF][midC].ocupada = false;
    matriz[f2][c2].ocupada = true;
}
}