package padroesDeCriacao;

public class EstaleiroMercante extends Estaleiro {

    @Override
    public Navio construirNavio() {
        System.out.println("•Construindo navio!");
        return new NavioMercante();
    }
}
