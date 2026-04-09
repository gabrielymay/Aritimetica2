import java.util.Scanner;

public class Aritimetica2 {
    public static void main(String[] args) {
        System.out.print("Estamos com 15% de desconto em produtos, informe o valor para saber: ");
        Scanner scan = new Scanner(System.in);

        int PREÇO = scan.nextInt();

        int DESCONTADO1 = (PREÇO * 15);
        int DESCONTADO2 = (DESCONTADO1 / 100);
        int DESCONTADOFINAL = (PREÇO - DESCONTADO2);

        System.out.println("Seu produto com o desconto aplicado, sairá no valor de: R$" + DESCONTADOFINAL);
    }
}
