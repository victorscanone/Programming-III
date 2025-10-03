package padroesDeEstrutura1;

public class ScroogeMcDuck implements Duck {
    @Override
    public void fly() {
        System.out.println("•Flying to the moon.");
    }

    @Override
    public void quack() {
        System.out.println("•Quack Quack!");
    }
}
