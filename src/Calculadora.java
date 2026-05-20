import java.util.Scanner;

public class Calculadora {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Me de o Primeiro Número");
        double num1 = sc.nextInt();

        System.out.println("Me de o Segundo Número");
        double num2 = sc.nextInt();

        System.out.println("Me de uma Operação");
        String operacao = sc.next();
        switch (operacao){
            case "+":
                System.out.println(num1+num2);
                break;
            case "-":
                System.out.println(num1-num2);
                break;
            case "/":
                System.out.println(num1/num2);
                break;
            case "*",".":
                System.out.println(num1*num2);
                break;
            default:
                System.out.println("coé mané");
        }
    }
}
