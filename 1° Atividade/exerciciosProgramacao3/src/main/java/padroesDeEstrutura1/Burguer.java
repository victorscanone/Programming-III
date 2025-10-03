package padroesDeEstrutura1;

public abstract class Burguer {
    String description = "Some Burguer";

    public String getDescription() {
        return description;
    }
    public abstract double cost();
}
