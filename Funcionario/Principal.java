package Heranca.Funcionario;

public class Principal {

	public static void main(String[] args) {
		Funcionario funcionario = new Funcionario("Joao da Silva", "12345679", "1200,00", "senior", "5A");
		System.out.println("Funcionario: ");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Cpf: " + funcionario.getCpf());
		System.out.println("Salario: " + funcionario.getSalario());
		System.out.println("Cargo: " + funcionario.getCargo());

		Atendente atendente = new Atendente("Joao da Silva", "12345679", "1200,00", "senior", "5A", 90.0);
		System.out.println("\nAtendente: ");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("Cpf: " + atendente.getCpf());
		System.out.println("Salario: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Ajuda de custo: " + atendente.getAjudadeCusto());

		Gerente gerente = new Gerente("Joao da Silva", "12345679", "1200,00", "senior", "5A", "12 beneficios",
				"10 premiações");
		System.out.println("\nGerente: ");
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("Cpf: " + gerente.getCpf());
		System.out.println("Salario: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Benefícios: " + gerente.getBeneficios());
		System.out.println("Premiações: " + gerente.getPremiacao());
	}
}