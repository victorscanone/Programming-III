package padroesDeCriacao;

public class EstaleiroDeGuerra extends Estaleiro {

    @Override
    public Navio construirNavio() {
        System.out.println("•Construindo navio!");
        return new NavioDeGuerra();
    }
}
