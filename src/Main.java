import animais.Passaros;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //aqui devemos importa o Scanner para deixar o usuario escrever
        Scanner sc = new Scanner(System.in);
        //coloco o valor como null para prevencao de erros
        Passaros ave = null;


        System.out.println("Sistema dos passaros");

        System.out.println("digite o tipo de bico: ");
        String bico = sc.nextLine();

        System.out.println("digite o tipo de pe: ");
        String pe = sc.nextLine();

        System.out.println("qual a cor do passaro: ");
        String cor = sc.nextLine();


        boolean imitarsons = false;
        while(true){
            System.out.println("o passaro consegue imitar sons: (s/n) ");
            String resposta = sc.nextLine().trim().toUpperCase();

            char primeiraLetra = resposta.charAt(0);

            if (primeiraLetra == 'S'){
                imitarsons = true;
                break;
            } else if (primeiraLetra == 'N') {
                imitarsons = false;
                break;
            } else {
                System.out.println("digite apenas s ou n ");
            }
        }
        
    }
}
