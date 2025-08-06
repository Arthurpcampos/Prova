import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo ao banco! ");




      Cliente c1 = new Cliente("Davi","294.643.626.37", "26573236785432");

      Cliente c2 = new Cliente("Douglas", "476.325.345.63", "17657483921456");

      Cliente c3 = new Cliente("Rafael", "27685476432", "28748473842842");



        ContaBancaria conta1 = new ContaBancaria(c1,100, 1500, 3500.0);
        ContaBancaria conta2 = new ContaBancaria(c2,101, 1000, 4000.0);
        ContaBancaria conta3 = new ContaBancaria(c3,102, 600, 2000.0);



       ContaBancaria[] contas = {conta1, conta2, conta3};

        System.out.println("Digite o numero da conta");
        int numeroDigitado = sc.nextInt();

        boolean encontrou = false;

        for (ContaBancaria conta: contas) {
            if (conta.getNumero()== numeroDigitado) {
                encontrou =true;
                System.out.println("\nConta encontrada:");
                conta.mostrarSaldo();
            }
        }


        System.out.println("Digite o valor que deseja depositar" );
        double deposito = sc.nextDouble();

        System.out.println("Digite o valor que deseja sacar: R$");
        double saque = sc.nextDouble();




















        }
    }
