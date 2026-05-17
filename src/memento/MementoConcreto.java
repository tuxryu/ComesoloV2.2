/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package memento;
import modelo.Celda;

/**
 *
 * @author arian
 */


public class MementoConcreto {
    public Celda[][] estado;

    public MementoConcreto(Celda[][] estado) {
        this.estado = estado;
    }
}
