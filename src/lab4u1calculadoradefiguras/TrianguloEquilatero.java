package lab4u1calculadoradefiguras;


import static java.lang.Math.sqrt;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adria
 */
public class TrianguloEquilatero implements FiguraGeometrica{
 //Creamos el campo lado
    private double lado;
  

    public TrianguloEquilatero(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }
    
    
    @Override
    public double calcularArea() {
        return (sqrt(3)/4)*lado*lado;
    }

    @Override
    public double calcularPerimetro() {
        return 3*lado;
    }

    @Override
    public String getNombre() {
        return "Triangulo Equilatero";
    }

}
