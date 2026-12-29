import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int valor, valduser;
        char resposta;
        boolean contn = true;
        System.out.println("tente adivinhar o numero");
        Random rand = new Random();
        Scanner log = new Scanner(System.in);
        valor = rand.nextInt(100)+ 1;
        while (contn) {
            System.out.println("digite um numero de 1 a 100 e acerte o numero aleatorio ");
            valduser = log.nextInt();
            if (valduser == valor) {
                System.out.println("parabens voce ganhou");
            } else {
                if (valduser < valor) {
                    System.out.println("errou o numero e maior do que " + valduser);
                } else {
                    System.out.println(" errou o numero e menor do que " + valduser);
                }
                System.out.println("Quer tentar novamente? (s/n)");
                resposta = log.next().charAt(0);
                if (resposta == 'n' || resposta == 'N') {
                    contn = false;
                    System.out.println("que pena o numero era" + valor);
                }
            }
        }
    }
}