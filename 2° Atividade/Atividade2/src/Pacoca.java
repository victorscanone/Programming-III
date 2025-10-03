public class Pacoca extends CodimentDecorator {
    private Acaiteria acaiteria;

    public Pacoca(Acaiteria acaiteria) {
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
        return "Paçoca!";
    }

    @Override
    public Double cost() {
        return 0.80 + acaiteria.cost();
    }
}
