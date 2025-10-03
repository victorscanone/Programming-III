public class Granola extends CodimentDecorator {
    private Acaiteria acaiteria;

    public Granola(Acaiteria acaiteria) {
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
        return "Granolas!";
    }

    @Override
    public Double cost() {
        return 1.25 + acaiteria.cost();
    }
}
