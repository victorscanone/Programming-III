package padroesDeEstrutura1;

public class Chesse  extends CondimentDecorator {
    Burguer burguer;

    public Chesse(Burguer burguer) {
        this.burguer = burguer;
    }

    public String getDescription() {
        return burguer.getDescription() + ", Chesse";
    }

    public double cost() {
        return 0.30 + burguer.cost();
    }
}
