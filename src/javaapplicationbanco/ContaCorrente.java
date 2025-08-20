/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplicationbanco;

/**
 *
 * @author Italo
 */
public class ContaCorrente {

    private int saldo;
    private int chequeEspecial;

    public ContaCorrente(int saldo, int chequeEspecial) {
        this.saldo = saldo;
        this.chequeEspecial = chequeEspecial;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public int getChequeEspecial() {
        return chequeEspecial;
    }

    public void setChequeEspecial(int chequeEspecial) {
        this.chequeEspecial = chequeEspecial;
    }

    public void sacar(int valor) {
        if (valor <= 0) {
            System.out.println("Não podemos sacar um valor negativo ou zero! Valor: " + valor);
        } else if (valor > (saldo + chequeEspecial)) {
            System.out.println("Operação negada! O cliente não tem saldo suficiente! Saldo Atual: " + (saldo + chequeEspecial));
        } else {
            saldo -= valor;
            System.out.println("Saque feito com sucesso! Valor: " + valor);
        }
    }

    public void depositar(int valor) {
        if (valor <= 0) {
            System.out.println("Não podemos depositar um valor negativo ou zero! Valor: " + valor);
        } else {
            saldo += valor;
            System.out.println("Deposito feito com sucesso: Saldo Atual: " + (saldo + chequeEspecial));
        }

    }

    public void extrato() {
        System.out.println("Saldo Atual: " + (saldo + chequeEspecial));

    }

    public void transferir(int valor, ContaCorrente c) {

        int deSaldo = this.getSaldo();
        if (deSaldo < valor) {
            System.out.println("Saldo insuficiente! Saldo: " + deSaldo);
            return;
        }

        this.setSaldo(deSaldo - valor);
        c.setSaldo(c.getSaldo() + valor);
        System.out.println("Trasnferencia de " + valor + " feito com sucesso!");

    }
}
