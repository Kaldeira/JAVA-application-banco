/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplicationbanco;

/**
 *
 * @author Italo
 */
public class JavaApplicationBanco {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        ContaCorrente conta = new ContaCorrente(1500, 0);
        ContaCorrente conta2 = new ContaCorrente(1200, 0);

        System.out.println("[Conta 1] Saldo Atual: " + conta.getSaldo());
        System.out.println("[Conta 2] Saldo Atual: " + conta2.getSaldo());

        conta.depositar(1337);
        conta.sacar(250);
        System.out.println("[Conta 1] Saldo Atual: " + conta.getSaldo());

        conta2.transferir(500, conta);
        System.out.println("[Conta 1] Saldo Atual: " + conta.getSaldo());
        System.out.println("[Conta 2] Saldo Atual: " + conta2.getSaldo());

    }

}
