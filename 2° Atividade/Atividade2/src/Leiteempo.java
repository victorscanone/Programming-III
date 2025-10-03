public class Leiteempo extends CodimentDecorator {
    private Acaiteria acaiteria;

    public Leiteempo(Acaiteria acaiteria) {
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
        return "Leite em pó!";
    }


    @Override
    public Double cost() {
        return 0.75 + acaiteria.cost();
    }
}
