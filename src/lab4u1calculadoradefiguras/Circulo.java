/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1calculadoradefiguras;
/**
 *
 * @author adria
 */
public class Circulo implements FiguraGeometrica{
    
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    
    
    @Override
    public double calcularArea(){
        return Math.PI *(radio*radio);
    }
    
    @Override
    public double calcularPerimetro(){
        return 2*Math.PI*radio;
    }
    
    @Override
    public String getNombre(){
        return "Circulo";
    }
}
