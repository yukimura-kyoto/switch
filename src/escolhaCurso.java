import java.util.Scanner;

public class escolhaCurso {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual curso você quer?" +
                "1 - Java" +
                "2 - Banco de Dados" +
                "3 - Desenvolvimento Web" +
                "4 - Redes");
        int a = sc.nextInt();

        switch (a){
            case 1:
                System.out.println("Curso Sobre a linguagem Java, Duração 4 Semestres");
                break;
            case 2:
                System.out.println("Curso para Banco de Dados, Duração 2 Semestres");
                break;
            case 3:
                System.out.println("Curso de Desenvolvimento Web, Duração 2 Semestres, Conhecimento em Front-end");
                break;
            case 4:
                System.out.println("Curso de Redes, Conhecimento sobre funcionamento de Redes, Duração 4 Semestres");
                break;
        }
    }
}
