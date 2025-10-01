package Heranca;

public class PesssoaJuridica extends Pessoa {

	private String cnpj;

	public PesssoaJuridica(String nome, String telefone, String cnpj) {
		super(nome, telefone);
		this.cnpj = cnpj;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;

	}

}
