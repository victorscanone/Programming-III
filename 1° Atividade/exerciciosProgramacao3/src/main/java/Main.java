import padroesDeCriacao.*;
import padroesDeEstrutura1.*;
import padroesDeEstrutura2.*;

public class Main {
    public static void main(String[] args) {

        // 1º - Descrever sobre as caracteristicas do:
        /*
                a) Simple Factory: as vantagens do simple factory são as que ele faz cada classe ter apenas uma tarefa
                e encapsula a criação dos objetos. Em vez de o pedido do tipo de objeto ser processado dentro da
                classe restaurante que nem o exemplo do senhor, ele passa para dentro de uma nova classe, a factory,
                que a função é de instanciar o objeto em tempo de execução.

                b) Factory method: diferente do Simple Factory o Factory Method é um padrão de projeto.
                Ele difere do anterior na parte de não delegar a criação do objeto para apenas uma classe. Ele
                cria 2 classes abstratas, uma para os objetos e outra para as fábricas que produzem seus objetos
                específicos.
                Na classe abstrata das fábricas tem o metodo para pedir o objeto, e o de criar o objeto, que está
                dentro do de pedir. Quando ocorre a reescrita do metodo de criar dentro da fábrica aí é possível
                definir os objetos que poderão ser criados nessa fábrica.
                Na classe abstrata dos objetos tem o metodo de criar o objeto, que é igual para todos objetos. Os
                objetos que extendem essa classe tem atributos própios que diferem uns dos outros.

                c) abstract factory: a vantagem desse padrão é que ele permite criar familia de produtos. Então se eu
                faço pizzas e hamburguers no meu restaurante, eu posso criar duas interfaces para cada tipo, e assim
                não precisar saber sobre os produtos concretos que são realmente criados.
        */

        // 2º - Implemente o exemplo da pizzaria do Factory method
        System.out.println("●Teste 2.1");
        Estaleiro estaleiro1 = new EstaleiroDeGuerra();
        Navio navio1 = estaleiro1.pedirNavio();
        System.out.println(navio1.toString() + "\n");

        System.out.println("●Teste 2.2");
        Estaleiro estaleiro2 = new EstaleiroMercante();
        Navio navio2 = estaleiro2.pedirNavio();
        System.out.println(navio2.toString() + "\n");

        // 3º - Implemente o exemplo do Singleton
        Politico prefeitoRecife = Politico.getInstance("João Campos", 31, "Prefeito", "Recife", "Pernambuco");
        Politico prefeitoCaruaru = Politico.getInstance("Domingos", 29, "Prefeito", "Caruaru", "Pernambuco");
        System.out.println("●Teste 3.1");
        System.out.println(prefeitoRecife.toString());
        System.out.println(prefeitoCaruaru.toString());

        System.out.println("\n●Teste 3.2");
        prefeitoCaruaru.setIdade(99);
        System.out.println(prefeitoRecife.toString());

        // 4º - Defina o princípio do conhecimento mínimo (PCM): esse princípio tem como objetivo diminuir a quantidade
        // de detalhes e interações de subclasses, no padrão de projeto Facade esse príncipio é fundamental, pois,
        // se toma cuidado com a forma como as interações ocorrem, evitando assim uma enxurrada de mudanças em várias
        // classes.

        // 5° - Implemente o exemplo do adapter, mas agora um pato se passando por uma galinha
        System.out.println("\n●Teste 5.1");
        Duck duck1 = new ScroogeMcDuck();
        System.out.println("The duck:");
        duck1.fly();
        duck1.quack();

        System.out.println("\n●Teste 5.2");
        Chicken duck2 = new DuckAdapter(duck1);
        System.out.println("The DuckAdapter:");
        duck2.fly();
        duck2.gobble();

        // 6° - Implemente o exemplo do Beverage em decorator, e visualize sua execução
        System.out.println("\n●Teste 6.1");
        Burguer burguer2 = new BigMac();
        burguer2 = new Meet(burguer2);
        burguer2 = new Meet(burguer2);
        System.out.println(burguer2.getDescription() + " $" + burguer2.cost());



        System.out.println("\n●Teste 6.2");
        Burguer burguer = new VegganBurguer();
        System.out.println(burguer.getDescription() + " $" + burguer.cost());

        System.out.println("\n●Teste 6.3");
        Burguer burguer3 = new ChesseBurguer();
        burguer3 = new Chesse(burguer3);
        burguer3 = new Meet(burguer3);
        System.out.println(burguer3.getDescription() + " $" + burguer3.cost());

        // 7° - Quais são as diferenças entre o padrão proxy e adapter: o objetivo do adapter é de fazer um objeto poder
        // se passar por outro, e faz isso atráves de uma adaptação de interfaces. Já o proxy tem como objetivo limitar
        // ou controlar o acesso do cliente até um objeto, seja antes ou depois do request.

        // 8° - Implemente o exemplo do Menu utilizando composite
        System.out.println("\n●Teste 8.1");
        Regiao rioDeJaneiro = new Estado("RIO", "No sudeste");
        Regiao pernambuco = new Estado("PERNAMBUCO", "No nordeste");
        Regiao amazonas = new Estado("AMAZONAS", "No norte");
        Regiao parana = new Estado("PARANA", "No sul");
        Regiao brasil = new Estado("Brasil", "Alguns estados");

        System.out.println("\n●Teste 8.2");
        brasil.add(rioDeJaneiro);
        brasil.add(pernambuco);
        brasil.add(amazonas);

        System.out.println("\n●Teste 8.3");
        pernambuco.add(new Cidade("Recife", "Capital", false, 1000000.00));
        rioDeJaneiro.add(new Cidade("Rio", "Capital", false, 2000000.00));
        amazonas.add(new Cidade("Manaus", "Capital", true, 100000.00));

        System.out.println("\n●Teste 8.4");
        Cartografo cartografo = new Cartografo(brasil);
        cartografo.printEstado();
    }
}