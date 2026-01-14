import java.util.Scanner;
import java.util.Locale;

public class FormularioDados {

    public static void main(String[] args) {
        // Configura o Scanner para aceitar pontos em vez de vírgulas em números decimais
        Scanner scanner;
        scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("--- !!!BEM VINDO ALUNO(a) EBAC!!! ---");
        System.out.println("--- FORMULÁRIO DE CADASTRO ---");

        // Coleta de dados
        System.out.print("Digite seu (Primeiro Nome): ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu sobrenome: ");
        String sobrenome = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite seu CPF (apenas números): ");
        String cpf = scanner.next();

        System.out.print("Digite sua altura (ex: 1.75): ");
        double altura = scanner.nextDouble();

        // Limpar o buffer do scanner antes de ler a próxima String
        scanner.nextLine();

        System.out.print("Digite seu estado civil: ");
        String estadoCivil = scanner.nextLine();

        // Exibição dos dados coletados
        System.out.println("\n--- DADOS COLETADOS ---");
        System.out.println("Nome Completo: " + nome + " " + sobrenome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("CPF: " + cpf);
        System.out.println("Altura: " + altura + "m");
        System.out.println("Estado Civil: " + estadoCivil);

        scanner.close();
    }
}
