package banco.model;

public class Cliente {

    private String nome;
    private String cpf;
    private String telefone;

    public Cliente(String nome,String cpf,String telefone) {

        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    private String formatarCpf() {

        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9, 11);
    }

    private String formatarTelefone() {

        return "(" + telefone.substring(0, 2) + ") " + telefone.substring(2, 3) + " " + telefone.substring(3, 7) + "-" + telefone.substring(7, 11);
    }

    @Override
    public String toString() {

        return "Nome: " + nome + "\nCPF: " + formatarCpf() + "\nTelefone: " + formatarTelefone();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {

        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {

        this.telefone = telefone;
    }
}

