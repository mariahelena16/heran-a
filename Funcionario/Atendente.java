package Heranca.Funcionario;

public class Atendente extends Funcionario {
	private Double ajudadeCusto;

	public Atendente(String nome, String cpf, String salario, String cargo, String departamento, Double ajudadeCusto) {
		super(nome, cpf, salario, cargo, departamento);
		this.ajudadeCusto = ajudadeCusto;

	}

	public Double geTAjudadeCusto() {
		return ajudadeCusto;

	}

	public void setAjudadeCusto(Double ajudadeCusto) {
		this.ajudadeCusto = ajudadeCusto;
	}
}