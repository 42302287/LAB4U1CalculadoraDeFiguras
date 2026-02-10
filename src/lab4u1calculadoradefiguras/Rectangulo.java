package lab4u1calculadoradefiguras;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adria
 */
public class Rectangulo implements FiguraGeometrica{
   
   private double base;
   private double altura; 

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
   
    @Override
    public double calcularArea(){
            return base*altura;
    }
    
    @Override
    public double calcularPerimetro(){
        return 2*(base+altura);
    }
    
    @Override
    public String getNombre(){
        return "Rectangulo";
    }
        
}
