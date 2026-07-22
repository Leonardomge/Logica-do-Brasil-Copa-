import java.util.Scanner;

public class JogoBrasil
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        boolean pegouEuropeu;

        System.out.println("Quem o Brasil vai pegar no mata-mata?");
        System.out.println("1 - Europeu");
        System.out.println("2 - Outro adversário");
        System.out.print("Digite sua opção: ");

        int opcao = scanner.nextInt();

        pegouEuropeu = (opcao == 1);

        if (pegouEuropeu)
        {
            System.out.println("Brasil Eliminado da Copa !");
        }
        else
        {
            System.out.println("Brasil avança na Copa !");
        }

        scanner.close();
    }
}