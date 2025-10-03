package padroesDeCriacao;

public class NavioDeGuerra extends Navio {

    @Override
    public void prepararNavio() {
        System.out.println("•Hasteando bandeiras...");
        System.out.println("•Chamando tripulação...");
        System.out.println("•Preparando canhões...");
    }

    @Override
    public String toString() {
        return "•Você está em um navio de guerra!";
    }
}
