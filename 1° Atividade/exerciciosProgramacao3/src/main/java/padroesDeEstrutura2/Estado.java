package padroesDeEstrutura2;

import java.util.ArrayList;
import java.util.Iterator;

public class Estado extends Regiao {

    ArrayList<Regiao> regiao = new ArrayList<>();
    String name;
    String description;

    public Estado(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public void add(Regiao regiao) {
        regiao.add(regiao);
    }

    @Override
    public void remove(Regiao regiao) {
        regiao.remove(regiao);
    }

    @Override
    public Regiao getChild(int i) {
        return regiao.get(i);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public void print() {
        System.out.printf("\n %s: %s\n====================\n", getName(), getDescription());

        Iterator<Regiao> iterator = regiao.iterator();
        while (iterator.hasNext()) {
            Regiao regiao = iterator.next();
            regiao.print();
        }
    }
}

