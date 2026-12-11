public class Cavaliere {
    private String nome;
    private Cavaliere maestro;

    public Cavaliere(String nome) {
        this.nome = nome;
    }

    public Cavaliere(String nome, Cavaliere maestro) {
        this.nome = nome;
        this.maestro = maestro;
    }

    public String getNome() {
        return nome;
    }

    public Cavaliere getMaestro() {
        return maestro;
    }

    public void setMaestro(Cavaliere maestro) {
        this.maestro = maestro;
    }
}
