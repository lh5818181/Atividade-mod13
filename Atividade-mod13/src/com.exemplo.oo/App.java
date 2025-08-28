
public class App {
    public static void main(String[] args) {

        // Criando um objeto da subclasse PessoaFisica
        PessoaFisica pessoaFisica = new PessoaFisica();
        pessoaFisica.setNome("João da Silva");
        pessoaFisica.setCpf("123.456.789-00");

        System.out.println("Pessoa Física:");
        System.out.println("Nome: " + pessoaFisica.getNome());
        System.out.println("CPF: " + pessoaFisica.getCpf());

        System.out.println("--------------------");

        // Criando um objeto da subclasse PessoaJuridica
        PessoaJuridica pessoaJuridica = new PessoaJuridica();
        pessoaJuridica.setNome("Empresa XYZ Ltda.");
        pessoaJuridica.setCnpj("00.000.000/0001-00");

        System.out.println("Pessoa Jurídica:");
        System.out.println("Nome: " + pessoaJuridica.getNome());
        System.out.println("CNPJ: " + pessoaJuridica.getCnpj());
    }
}