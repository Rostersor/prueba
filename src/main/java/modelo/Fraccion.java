/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Edu
 */
public class Fraccion {
    public int numerador;
    public int denominador;
    public String tipoFraccion;
    
    // Métodos 

    @Override
    public String toString() {
         return numerador+ "/" +denominador+" Es una fraccion "+tipoFraccion;
    }
    
}
