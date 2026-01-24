package Models;

public class Quarto {
    private int numQuarto;
    private int idTipologia;

    public Quarto(int numQuarto, int idTipologia) {
        this.numQuarto = numQuarto;
        this.idTipologia = idTipologia;
    }

    public int getNumQuarto() {
        return numQuarto;
    }

    public int getIdTipologia() {
        return idTipologia;
    }
}
