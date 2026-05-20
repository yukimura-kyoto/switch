import java.util.Scanner;

public class verificacaoVogais {
    static void main() {
        Scanner sc = new Scanner(System.in);

        boolean funciona = true;

        do {
            System.out.println("Digite uma letra do alfabeto");
            String a = sc.next();

            System.out.println("Tem Certeza? (Y/N)");
            String b = sc.next();
            switch (b) {
                case "Y", "y":
                    switch (a) {
                        case "A", "E", "I", "O", "U", "a", "e", "i", "o", "u":
                            System.out.println("é uma vogal");
                            break;
                        default:
                            System.out.println("Não é uma vogal");
                    }
                    break;
                case "N", "n":
                    System.out.println("Tem ABSOLUTA certeza?(Y/N)");
                    String c = sc.next();
                    switch (c) {
                        case "Y", "y":
                            switch (a) {
                                case "A", "E", "I", "O", "U", "a", "e", "i", "o", "u":
                                    System.out.println("é uma vogal");
                                    break;
                                default:
                                    System.out.println("Não é uma vogal");
                            }
                            break;
                        case "N", "n":
                            funciona = false;
                            break;
                    }
                    break;

            }
        } while (funciona);
    }
}
