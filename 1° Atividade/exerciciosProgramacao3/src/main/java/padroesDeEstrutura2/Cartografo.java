package padroesDeEstrutura2;

public class Cartografo {
    Regiao todoEstados;

    public Cartografo(Regiao todoEstados) {
        this.todoEstados = todoEstados;
    }

    public void printEstado() {
        todoEstados.print();
    }
}
