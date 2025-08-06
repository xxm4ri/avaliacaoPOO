public class ContaBancaria {

    //atributos

    public int numero;
    public Cliente cliente;
    public double saldo;
    public double limite;


    public ContaBancaria() {

    }

    //métodos getters e setters

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }

    //métodos

 public void depositar(double valor){
        if(valor> 0) {
            saldo += valor;
            System.out.println("Déposito de R$" + valor + "realizado com sucesso!");
        } else {
            System.out.println("valor inválido para déposito.");
        }
        }

 public void sacar(){
    System.out.println("Saque seu dinheiro.");
}

 public void exibirSaldo() {
     System.out.println("Seu saldo é:" + saldo);
 }

//Construtor

    public ContaBancaria(int numero, Cliente cliente, double saldo, double limite) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.limite = limite;
    }

    @Override
    public String toString() {
        return "ContaBancaria[numero=" + numero + " cliente=" + cliente + " saldo=" + saldo  + "limite=" + limite;
    }

        }



