package Heranca;

public class Prinipal {

	public static void main(String[] args) {

		Pessoa pessoa = new Pessoa("Joao da Silva", "(11)9977778");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone: " + pessoa.getTelefone());

		PessoaFisica pessoaFisica = new PessoaFisica("Joao da Silva", "(11)9977778", "12345678", "1234567");
		System.out.println("\nPessoa Física: ");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("RG: " + pessoaFisica.getRg());
		System.out.println("CPF: " + pessoaFisica.getCpf());

		PesssoaJuridica pessoaJuridica = new PesssoaJuridica("Empresa X", "(11)9988888", "12.345.678/0001-99");
		System.out.println("\nPessoa Jurídica: ");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("CNPJ: " + pessoaJuridica.getCnpj());
	}
}