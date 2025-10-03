package padroesDeEstrutura1;

public class Meet extends CondimentDecorator {
    Burguer burguer;

    public Meet(Burguer burguer) {
        this.burguer = burguer;
    }

    public String getDescription() {
        return burguer.getDescription() + ", Meet";
    }

    public double cost() {
        return 1.10 + burguer.cost();
    }
}

