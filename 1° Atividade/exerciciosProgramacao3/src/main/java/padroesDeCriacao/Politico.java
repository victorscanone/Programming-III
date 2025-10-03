package padroesDeCriacao;

public class Politico { // ----> Singleton para prefeito da cidade

    private static volatile Politico instance;
    private String nome;
    private int idade;
    private String cargo;
    private String cidade;
    private String estado;

    private Politico(String nome, int idade, String cargo, String cidade, String estado) {
        this.nome = nome;
        this.idade = idade;
        this.cargo = cargo;
        this.cidade = cidade;
        this.estado = estado;
    }

    public static Politico getInstance(String nome, int idade, String cargo, String cidade, String estado) {
        if (instance == null) {
            synchronized (Politico.class) {
                if (instance == null) {
                    instance = new Politico(nome, idade, cargo, cidade, estado);
                }
            }
        }
        return instance;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format("•%s tem %d anos e é o %s de %s, que fica no estado de %s.", this.nome, this.idade, this.cargo, this.cidade, this.estado);
    }
}
