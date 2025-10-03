package padroesDeEstrutura1;

public class DuckAdapter implements Chicken {
    Duck duck;

    public DuckAdapter(Duck duck) {
        this.duck = duck;
    }

    @Override
    public void fly() {
        System.out.println("•The duck flew 1/5 of it's fly.");
    }

    @Override
    public void gobble() {
        duck.quack();
    }
}
