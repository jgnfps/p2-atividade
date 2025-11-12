package aula;

import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        ArrayList<FormaBidimensional> formas2D = new ArrayList<>();
        ArrayList<FormaTridimensional> formas3D = new ArrayList<>();

        formas2D.add(new Circulo("Circulo", 5.0));
        formas2D.add(new Retangulo("Retangulo", 4.0, 7.0));
        formas2D.add(new Quadrado("Quadrado", 4.0, 4.0));

        formas3D.add(new Cubo("Cubo ", 5.0));

        System.out.println("Formas 2D");

        for(FormaBidimensional forma : formas2D){
            System.out.println("Nome " + forma.getNome());
            System.out.println("Area " + forma.calcularArea());
            System.out.println("Perimetro " + forma.calcularPerimetro());
        }

        System.out.println("Formas 3D");

        for(FormaTridimensional forma : formas3D){
            System.out.println("Nome " + forma.getNome());
            System.out.println("Area " + forma.calcularArea());
            System.out.println("Volume " + forma.calcularVolume());
        }
    }
}