package Models.Pessoa;

public class Cliente extends Pessoa {

    private String dataNascimento;
    private Boolean consentimento;


    public Cliente(String id, String nome, String nacionalidade, String email, String telemovel, String dataNascimento, Boolean consentimento) {
        super(id, nome, nacionalidade, email, telemovel);
        this.dataNascimento = dataNascimento;
        this.consentimento = consentimento;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public Boolean getConsentimento() {
        return consentimento;
    }
}
