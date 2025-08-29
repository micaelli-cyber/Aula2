import java.util.Scanner;

public class CalculandoIdade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira seu ano de nascimento: ");
        int anoNascimento = scanner.nextInt();

        System.out.println("Insira o ano atual: ");
        int anoAtual = scanner.nextInt();

        int idade = anoAtual - anoNascimento;

        System.out.println("Você tem " + idade + " Anos" );

        scanner.close();

    }

}

