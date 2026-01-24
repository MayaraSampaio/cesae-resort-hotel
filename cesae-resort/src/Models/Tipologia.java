package Models;

public class Tipologia {
    private int id;
    private String descricao;
    private double precoSemana;

    public Tipologia(int id, String descricao, double precoSemana) {
        this.id = id;
        this.descricao = descricao;
        this.precoSemana = precoSemana;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPrecoSemana() {
        return precoSemana;
    }
}
