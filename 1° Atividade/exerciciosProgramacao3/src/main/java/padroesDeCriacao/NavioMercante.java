package padroesDeCriacao;

public class NavioMercante extends Navio {

    @Override
    public void prepararNavio() {
        System.out.println("•Hasteando bandeiras...");
        System.out.println("•Chamando tripulação...");
        System.out.println("•Preparando mercadorias...");
    }

    @Override
    public String toString() {
        return "•Você está em um navio mercante!";
    }
}
