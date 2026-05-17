/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
public class Celda {
    public int fila, col; //para coordenadas
    public boolean ocupada;// true si hay una pieza

    public Celda(int f, int c, boolean o) {
        fila = f; //guarda la fila
        col = c; //guarda la columna recibida
        ocupada = o; //gurda si esta ocupada
    }
}