package br.com.banco;

import java.util.Scanner;

import br.com.banco.exception.ContaNaoCriadaException;
import br.com.banco.exception.NomeInvalidoException;
import br.com.banco.exception.SaldoInsufucienteException;
import br.com.banco.exception.ValorDepositoInvalidoException;

public class GerenciadorDeContaBancaria {
     public static void main(String[] args) {
         Scanner leitor = new Scanner(System.in);
         int respostaTipoConta;
         int resposta = 0;
         String respostaTitularConta;
         double valorDeposito;
         double valorSaque;
         ContaBancaria conta = null;

        while (resposta != 4) {
            System.out.println("<< MENU >>");
            System.out.println("------------------------");
            System.out.println("1.Criar Conta");
            System.out.println("2.Depositar");
            System.out.println("3.Sacar ");
            System.out.println("4.Sair ");
            System.out.println("5.Exibir Dados");
            System.out.println("Digite a opcao desejada:");

            resposta = leitor.nextInt();  

            switch (resposta) {
                case 1:
                    try{
                        leitor.nextLine();
                        System.out.println("Digite o nome do titular:");
                        respostaTitularConta = leitor.nextLine();  
                        System.out.println("---------------------------");
                        System.out.println("Digite o numero da conta (ex: 1001):");
                        int numeroConta = leitor.nextInt();
                
                        System.out.println("Digite o numero referente ao tipo da conta:");
                        System.out.println("1.Conta Corrente");
                        System.out.println("2.Conta Poupança");
                        respostaTipoConta = leitor.nextInt(); 

                    
                        if (respostaTipoConta == 1) {
                            ContaCorrente c1 = new ContaCorrente(respostaTitularConta, numeroConta);
                            conta = c1;
                            System.out.println("\n>> Conta Corrente criada com sucesso! <<");
                        }else if(respostaTipoConta == 2){
                            ContaPoupanca p1 = new ContaPoupanca(respostaTitularConta, numeroConta);
                            conta = p1;
                            System.out.println("\n>> Conta Poupança criada com sucesso! <<");
                        }else{
                            System.out.println("Resposta inválida! Digite uma das opcoes.");
                            leitor.nextLine();
                            leitor.nextLine();
                        }
                        } catch (java.util.InputMismatchException e) {
                            System.out.println("\n[ERRO]: O número da conta deve conter apenas digitos numéricos!");
                            System.out.println("Precione [ENTER] para continuar");
                            leitor.nextLine();
                            leitor.nextLine();

                        } catch (NomeInvalidoException e) {
                            System.out.println("\n[FALHA NA CRIAÇÃO]:" + e.getMessage());
                            conta = null;
                            System.out.println("Precione [ENTER] para continuar");
                            leitor.nextLine();
                            leitor.nextLine();
                    }
                        break;
                    case 2:
                        try {
                        if (conta == null) {
                            throw new ContaNaoCriadaException("[ERRO]: Voce precisa criar uma conta antes de realizar um depósito");
                        }
                        System.out.println("\n--- DEPÓSITO ---");
                        System.out.println("Digite o valor que deseja Depositar:");
                        valorDeposito = leitor.nextDouble();
                        
                        conta.depositar(valorDeposito);
                        System.out.println("\n>> Depósito realizado com sucesso! <<");
                        
                        } catch (ValorDepositoInvalidoException e) {
                            System.out.println("\n[FALHA NO DEPÓSITO]: " + e.getMessage());
                            leitor.nextLine();
                            System.out.println("Precione [ENTER] para continuar");
                            leitor.nextLine();
                            leitor.nextLine();
                        } catch (ContaNaoCriadaException e){
                            System.out.println("\n[ACESSO NEGADO]: " + e.getMessage());
                            System.out.println("Pressione ENTER para continuar...");
                            leitor.nextLine();
                            leitor.nextLine();
                        }
                        break; 
                    case 3:
                        try {
                        if (conta == null) {
                            throw new ContaNaoCriadaException("[ERRO]: Voce precisa criar uma conta antes de realizar um saque");
                        }
                        System.out.println("\n--- SAQUE ---");
                        System.out.println("Digite o valor que deseja Sacar:");
                        valorSaque = leitor.nextDouble();
                            conta.sacar(valorSaque);
                            System.out.println("\n>> Saque realizado com sucesso! <<");
                        } catch (SaldoInsufucienteException e) {
                            System.out.println("\n[FALHA NO SAQUE]: " + e.getMessage());
                            System.out.println("Precione [ENTER] para continuar");
                            leitor.nextLine();
                            leitor.nextLine();                                                    
                        } catch (ContaNaoCriadaException e){
                            System.out.println("\n[ACESSO NEGADO]: " + e.getMessage());
                            System.out.println("Pressione ENTER para continuar...");
                            leitor.nextLine();
                            leitor.nextLine();
                        }
                        break;
                     case 4:
                        System.out.println("Saindo do sistema... Até logo!");
                        break;
                     case 5:
                        try{
                        if (conta == null) {
                            throw new ContaNaoCriadaException("[ERRO]: Voce precisa criar uma conta antes de antes de exibir os dados");
                        }
                        System.out.println("-------------------------");
                        System.out.println("      DADOS DA CONTA     ");
                        System.out.println("-------------------------");
                        conta.exibirDados();
                        leitor.nextLine();
                        leitor.nextLine();
                        } catch (ContaNaoCriadaException e) {
                            System.out.println("\n[ACESSO NEGADO]: " + e.getMessage());
                            System.out.println("Pressione ENTER para continuar...");
                            leitor.nextLine();
                            leitor.nextLine();
                        }
                        break; 

                     default:
                        System.out.println("\n >>> [ERRO]: DIGITE UMA DAS OPCOES ACIMA! <<< \n");
                        System.out.println("Precione [ENTER] para continuar");
                        leitor.nextLine();
                        leitor.nextLine(); 
                        break;
        };
      }
      leitor.close();
 }

}