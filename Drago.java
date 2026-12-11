public class Drago {
    private String nome;
    private Cavaliere cacciatore;

    public Drago(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public Cavaliere getCacciatore() {
        return cacciatore;
    }

    public void setCacciatore(Cavaliere cacciatore) {
        this.cacciatore = cacciatore;
    }
}
