//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Exemplo exemplo; // é um objeto derivado da classe Exemplo
        //Instanciação de um objeto da classe Exemplo
        exemplo = new Exemplo();
        exemplo.nome = "Mariana";

        Cadeira cadeira;
        cadeira = new Cadeira();
        cadeira.material = "Espuma";
        cadeira.modelo = "Gamer";
        cadeira.cor = "Preto";
        cadeira.largura = "80 cm";
        cadeira.altura = "50 cm";
        cadeira.comprimento = "62 cm";
        cadeira.marca = "Rise";

        Cliente cliente;
        cliente = new Cliente();
        cliente.nome = "Maria Carolina dos Santos";
        cliente.cpf = "12345678911";
        cliente.cnpj = "45678904321456";

        cliente = new Cliente();
        cliente.nome = "Valdimir Ferreira";
        cliente.cpf = "12345678912";
        cliente.cnpj = "45678904321465";

        cliente = new Cliente();
        cliente.nome = "Rebeca Oliveira";
        cliente.cpf = "12345678913";
        cliente.cnpj = "45678904321470";


        ContaBancaria contaBancaria;
        contaBancaria = new ContaBancaria();
        contaBancaria.setNumero(1100);
        contaBancaria.saldo = 35750;
        contaBancaria.setLimite(10000);


       ContaEspecial contaEspecial;
        contaEspecial = new ContaEspecial();
        contaEspecial.taxaJuros = 2.3;
        contaEspecial = new ContaEspecial();
        contaEspecial.taxaJuros = 5.0;
        contaEspecial = new ContaEspecial();
        contaEspecial.taxaJuros = 11;



    }
}