package lab4u1calculadoradefiguras;


import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adria
 */
public class CalculadoraFiguras {
  
    private ArrayList<FiguraGeometrica>Figuras;
    
    public CalculadoraFiguras(){
    Figuras = new ArrayList<>();
}
    
    public void addFigura(FiguraGeometrica Items){
        Figuras.add(Items);
    }
    
    public void imprimirColeccionFiguras(){
        for(FiguraGeometrica Figura : Figuras){
        System.out.println("Nombre de la figura: " + Figura.getNombre());
        System.out.println("Area: " + Figura.calcularArea());
        System.out.println("Perimetro: "+ Figura.calcularPerimetro());
             }
    }
}
