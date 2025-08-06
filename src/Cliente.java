public class Cliente {

    //atributos

    public String nome;
    public String cpf;
    public String cnpj;

    public Cliente() {

    }
// métodos getters e setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCnpj() {
        return cnpj;
    }
    public void imprimir(){

    }

    //construtor

    public Cliente(String nome, String cpf, String cnpj){
        this.nome = nome;
        this.cpf = cpf;
        this.cnpj = cnpj;
    }

    @Override
    public String toString(){
        return "Cliente[nome=" + nome + "cpf=" + cpf + "cnpj=" + cnpj;
    }

}
