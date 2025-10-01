package Heranca.Funcionario;

public class Gerente extends Funcionario {
	private String beneficios;
	private String premiacao;

	public Gerente(String nome, String cpf, String salario, String cargo, String departamento, String beneficios,
			String premiacao) {
		super(nome, cpf, salario, cargo, departamento);
		this.beneficios = beneficios;
		this.premiacao = premiacao;

	}

	public String getPremiacao() {
		return premiacao;

	}

	public void setPremiacao(String premiacao) {
		this.premiacao = premiacao;
	}

	public String getBeneficios() {
		return beneficios;

	}

	public void setBeneficios(String beneficios) {
		this.beneficios = beneficios;
	}
}
