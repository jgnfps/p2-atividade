package aula;

public abstract class FormaTridimensional extends FormaGeometrica{
    @Override
    public abstract double calcularArea();

    public FormaTridimensional(String nome){
        super(nome);
    }

    public abstract double calcularVolume();
}
