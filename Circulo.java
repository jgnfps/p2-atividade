package aula;

public class Circulo extends FormaBidimensional{
    private double raio;

    public Circulo(String nome, double raio) {
        super(nome);
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        double valorTotal = raio * raio * 2 * Math.PI;

        return valorTotal;
    }

    @Override
    public double calcularPerimetro() {
        double valorTotal = Math.PI * 2 * raio;

        return valorTotal;
    }

}
