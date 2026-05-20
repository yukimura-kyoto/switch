import java.util.Scanner;

public class caixaEletronico {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Menu" +
                "1 - Consultar Saldo" +
                "2 - Sacar Dinheiro" +
                "3 - Depositar Dinheiro" +
                "4 - Sair");
        int a = sc.nextInt();
        switch (a){
            case 1:
                System.out.println("Mostrando Saldo: 67");
                break;
            case 2:
                System.out.println("Sacando Dinheiro");
                break;
            case 3:
                System.out.println("Depositar Dinheiro");
                break;
            case 4:
                System.out.println("Saindo");
                break;
            default:

        }
    }
}
