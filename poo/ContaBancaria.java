package poo;

public class ContaBancaria {
    private String nomeCorrentista;
    private double saldo;

    public ContaBancaria(String n, double s){
        this.nomeCorrentista = n;
        this.saldo = s;
    }
    
    public double getSaldo() {return saldo;}

    public String getNome() {return nomeCorrentista;}

    public void deposita(double quantia) {saldo += quantia;}

    public boolean retira (double quantia){
        if (quantia > 0 && quantia <= this.saldo){
            saldo -= quantia;
            return true;
        }
        return false;
    }

    public boolean transferencia (double valor, ContaBancaria conta){

        if (this.retira(valor)){
            conta.deposita(valor);
            return true;
        }
        return false;
    }
}
