public class ContaEspecial extends ContaBancaria{

    //atributos

    public double taxaJuros;
    public int numero;
    public Cliente cliente;
    public double saldo;
    public double limite;

    public double getTaxaJuros() {
        return taxaJuros;
    }

    public void setTaxaJuros(double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    @Override
    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public int getNumero() {
        return numero;
    }

    @Override
    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public double getLimite() {
        return limite;
    }

    //construtor
    public ContaEspecial() {
        this.taxaJuros = taxaJuros;
        this.numero =numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.limite = limite;
    }

    //métodos
    public void exibirJuros() {
        System.out.println("Taxa de Juros:" + taxaJuros);
    }
}

