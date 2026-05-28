/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
public class Imprimir {
   
    public static void main(String[] args) {

        Figura rectangulo = new Rectangulo(4, 6);
        Figura triangulo = new Triangulo(8, 5);

        rectangulo.mostrarFigura();
        System.out.println("Área rectángulo: " + rectangulo.calcularArea());

        triangulo.mostrarFigura();
        System.out.println("Área triángulo: " + triangulo.calcularArea());
    }
}
