import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Calcular imposto sobre salário
        /* se o salário for R$ 3002.00, a taxa que incide é de 8% apenas sobre R$ 1000.00, pois a faixa de
salário que fica de R$ 0.00 até R$ 2000.00 é isenta de Imposto de Renda. No exemplo fornecido (abaixo), a taxa é
de 8% sobre R$ 1000.00 + 18% sobre R$ 2.00, o que resulta em R$ 80.36 no total. O valor deve ser impresso com
duas casas decimais. */

        System.out.println("Vamos saber se você precisa pagar imposto de rende, digite seu salário: ");
        double rombus = sc.nextDouble();
        double imposto = 0;

        if (rombus > 0 && rombus <= 2000){
            System.out.println("Isento de impostos");
        } else if (rombus > 2000.01 && rombus <= 3000.00) {
            rombus -= 2000;
            imposto = (rombus - 2000) * 0.08;
            System.out.printf("Valor a pagar do imposto: %.2f%n ", imposto);
        } else if (rombus > 3000.01 && rombus <= 4500.00){
            rombus -= 2000;
            imposto = (rombus - 3000) * 0.18 + 1000 + 0.08;
            System.out.printf("Valor a pagar do imposto: %.2f%n ", imposto);
        } else{
            imposto = (rombus - 4500.0) * 0.28 + 1500.0 * 0.18 + 1000.0 * 0.08;
        }


    }
}