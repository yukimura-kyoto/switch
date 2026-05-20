import java.util.Scanner;

public class Cardapio_Lanchonete {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nick's Burguer \n"+
                "Codigo | Produto | Preço\n"+
                "1 | X-Buguer | R$ 15,00\n"+"2 | X-Salada | R$ 18,00\n"+"3 | Refrigerante | R$ 7,00\n"+"4 | Batata Frita | R$ 12,00\n");

        System.out.println("Faça a escolha utilizando o Codigo do Produto");
        int a = sc.nextInt();

        switch (a){
            case 1:
                System.out.println("X-Burguer \n"+"R$ 15,00");
                break;
            case 2:
                System.out.println("X-Salada \n"+"R$ 18,00");
                break;
            case 3:
                System.out.println("Refrigerante \n"+"R$ 7,00");
                break;
            case 4:
                System.out.println("Batata Frita \n"+"R$ 12,00");
                break;
        }
    }
}
