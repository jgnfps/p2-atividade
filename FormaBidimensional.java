package aula;

public abstract class FormaBidimensional extends FormaGeometrica{

    @Override
    public abstract double calcularArea();

    public FormaBidimensional(String nome){
        super(nome);
    }

    public abstract double calcularPerimetro();
}
