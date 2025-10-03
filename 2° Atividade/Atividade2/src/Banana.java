public class Banana extends CodimentDecorator {
    private Acaiteria acaiteria;

    public Banana(Acaiteria acaiteria) {
        this.acaiteria = acaiteria;
    }

    public Acaiteria getAcaiteria() {
        return acaiteria;
    }

    public void setAcaiteria(Acaiteria acaiteria) {
        this.acaiteria = acaiteria;
    }

    @Override
    public String getDescription() {
        return "Banana!";
    }

    @Override
    public Double cost() {
        return 0.75 + acaiteria.cost();
    }
}
