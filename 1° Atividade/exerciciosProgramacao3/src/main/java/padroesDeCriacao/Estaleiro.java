package padroesDeCriacao;

public abstract class Estaleiro {
    public Navio pedirNavio() {
        Navio navio = construirNavio();
        navio.prepararNavio();
        return navio;
    }

    public abstract Navio construirNavio();
}
