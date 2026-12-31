import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final double LIMITE_COMPROMETIMENTO = 0.30;
        var scanner = new Scanner(System.in);
        System.out.println("Qual é o seu salário mensal?");

        // input
        var salario = scanner.nextDouble();
        System.out.println("Qual o valor da compra?");
        var valorCompra = scanner.nextDouble();
        System.out.println("Qual a quantidade de parcelas?");
        var parcelas = scanner.nextInt();
        System.out.println("Tem nome limpo?");
        var nomeLimpo = scanner.nextBoolean();
        System.out.println("É cliente VIP?");
        var vip = scanner.nextBoolean();

        // process
        double valorFinal = aplicarAjusteVip(vip, valorCompra);
        double valorParcela = valorFinal / parcelas;
        double limiteMaximo = salario * LIMITE_COMPROMETIMENTO;

        if (parcelas < 1 || parcelas > 24) {
            System.out.println("Erro: a quantidade de parcelas deve ser entre 1 e 24.");
            scanner.close();
            return;
        }

        boolean aprovado = (valorParcela <= limiteMaximo) && (nomeLimpo || vip);

        String status = aprovado ? "APROVADO" : "RECUSADO";

        // output
        System.out.printf("Valor final: R$ %.2f%n", valorFinal);
        System.out.printf("Parcela (%dx): R$ %.2f%n", parcelas, valorParcela);
        System.out.printf("Status: %s%n", status);

        scanner.close();
    }

    // classe do desconto para VIP's
    static double aplicarAjusteVip(boolean vip, double valorCompra) {
        if (vip) {
            valorCompra *= 0.95;
        } else {
            valorCompra *= 1.10;
        }
        return valorCompra;
    }
}