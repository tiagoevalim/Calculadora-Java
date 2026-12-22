
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("Olá, mundo!");
        int opcao;

        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("=======================================");
            System.out.println("         escolha a opção               ");
            System.out.println("1-soma");
            System.out.println("2-subtração");
            System.out.println("3-multiplicação");
            System.out.println("4-divisão");
            System.out.println("5-tabuada");
            System.out.println("0-sair");
            System.out.println("=======================================");
            System.err.println("Insira a opção");

            //while (opcao != 0) {
            opcao = sc.nextInt();
            if (opcao == 0) {
                break;
            }
            if (opcao == 5) {
                int valorc;
                 System.out.println("Insira o valor da tabuada");
                valorc = sc.nextInt();
                for (int i = 1; i <= 10; i++) {
                    System.out.printf("%d X %d = %d%n", valorc, i, (valorc * i));
                }

            }
            System.err.println("Insira a opção");
            opcao = sc.nextInt();
            if (opcao == 0) {
                break;
            }
                double valorA;
                double valorB;
                double resultado;
                System.out.println("Insira o primeiro valor");
                valorA = sc.nextDouble();
                System.out.println("Insira o segundo valor");
                valorB = sc.nextDouble();
                switch (opcao) {
                    case 1:
                        resultado = valorA + valorB;
                        System.out.printf("Resultado da soma é %.2f%n", resultado);
                        break;
                    case 2:
                        resultado = valorA - valorB;
                        System.out.printf("Resultado da soma é %.2f%n", resultado);

                        break;
                    case 3:
                        resultado = valorA * valorB;
                        System.out.printf("Resultado da soma é %.2f%n", resultado);
                        break;
                    case 4:
                        if (valorB == 0) {
                            System.out.println("resultado da divisão invalido");
                        } else {
                            resultado = valorA / valorB;
                            System.out.printf("Resultado da soma é %.2f%n", resultado);

                        }
                        break;
                    default:
                        System.out.println("opção invalida");
                }

            }
            while (opcao != 0);

            sc.close();

        }

    }
