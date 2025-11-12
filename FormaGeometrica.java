package aula;

public abstract class FormaGeometrica {
    private String nome;

    public abstract double calcularArea();

    public FormaGeometrica(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

}

