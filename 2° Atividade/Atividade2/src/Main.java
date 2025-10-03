import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        * 1° - Utilize o padrão decorator para organizar a operação de uma Açaiteria.
        * ° Necessário executar os decoradores na Main
        *
        * 2° - Fluxograma desejado no próximo slide.
        * */

        Main obj = new Main();
        Acaiteria acai;

        String opc;

        while (true) {
            obj.espaco();
            System.out.println("----------------");
            System.out.println("> Açaí Belém <");
            System.out.println("----------------");
            System.out.println("[1] Comprar Açaí");
            System.out.println("[2] Sair");
            System.out.println("----------------");
            System.out.print("[?] ---> ");
            Scanner input = new Scanner(System.in);
            opc = input.next();
            if (opc.equals("1")) {
                obj.espaco();
                while (true) {
                    System.out.println("----------------");
                    System.out.println("[1] Açaí de 1L");
                    System.out.println("[2] Açaí de 500ml");
                    System.out.println("[3] Açaí de 300ml");
                    System.out.println("");
                    System.out.println("[4] Voltar");
                    System.out.println("----------------");
                    System.out.print("[?] ---> ");
                    opc = input.next();

                    if (opc.equals("1")) {
                        acai = new UmLitro();
                        obj.espaco();
                        obj.adicionais(acai);
                    } else if (opc.equals("2")) {
                        acai = new MeioLitro();
                        obj.espaco();
                        obj.adicionais(acai);
                    } else if (opc.equals("3")) {
                        acai = new a300ml();
                        obj.espaco();
                        obj.adicionais(acai);
                    } else if (opc.equals("4")) {
                        break;
                    } else {
                        obj.espaco();
                        System.out.println("OPÇÃO INVALIDA!");
                    }
                }
            } else if (opc.equals("2")) {
                obj.espaco();
                System.out.println("VOLTE SEMPRE!");
                break;
            } else {
                obj.espaco();
                System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }

    public void espaco() {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    public void adicionais(Acaiteria acai) {
        Main obj = new Main();

        String opc;
        Scanner input = new Scanner(System.in);

        while(true) {
            System.out.println("MENU");
            System.out.println("----------------");
            System.out.println("[1] Banana");
            System.out.println("[2] Granola");
            System.out.println("[3] Leite em pó");
            System.out.println("[4] Paçoca");
            System.out.println("[5] Ver custo");
            System.out.println("[6] Comprar");
            System.out.println("");
            System.out.println("[7] Voltar");
            System.out.println("----------------");
            System.out.print("[?] ---> ");
            opc = input.next();
            if(opc.equals("1")) {
                obj.espaco();
                System.out.println("Adicionado: Banana");
                acai = new Banana(acai);
            } else if (opc.equals("2")) {
                obj.espaco();
                System.out.println("Adicionado: Granola");
                acai = new Granola(acai);
            } else if (opc.equals("3")) {
                obj.espaco();
                System.out.println("Adicionado: Leite em pó");
                acai = new Leiteempo(acai);
            } else if (opc.equals("4")) {
                obj.espaco();
                System.out.println("Adicionado: Paçoca");
                acai = new Pacoca(acai);
            } else if (opc.equals("5")) {
                obj.espaco();
                System.out.printf("O custo é: %.2f\n", acai.cost());
            } else if (opc.equals("6")) {
                obj.espaco();
                System.out.printf("Compra realizada no valor de: %.2f\n", acai.cost());
                break;
            } else if (opc.equals("7")) {
                break;
            }
        }
    }
}
