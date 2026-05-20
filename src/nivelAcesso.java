import java.util.Scanner;

public class nivelAcesso {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual sua Classificação de Usuario?" +
                "A - Administrador" +
                "F - Funcionario" +
                "C - Cliente");
        String a = sc.next();

        switch (a){
            case "A","a":
                System.out.println("Acesso Total");
                break;
            case "F","f":
                System.out.println("Acesso Parcial");
                break;
            case "C","c":
                System.out.println("Acesso apenas para ver");
                break;
            default:
                System.out.println("parooooo");
        }
    }
}
