package padroesDeEstrutura2;

public class Cidade extends Regiao {
    String name;
    String description;
    boolean landLocked;
    double population;

    public Cidade(String name, String description,
                    boolean landLocked, double population) {
        this.name = name;
        this.description = description;
        this.landLocked = landLocked;
        this.population = population;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPopulation() {
        return population;
    }

    @Override

    public boolean isLandlocked() {
        return landLocked;
    }

    @Override
    public void print() {
        System.out.print("  " + getName());
        if (isLandlocked()) {
            System.out.print("(Locked)");
        }
        System.out.println(", Population: " + getPopulation());
        System.out.println("     -- " + getDescription());
    }
}
