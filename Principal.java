package exercicioHeranca;

public class Principal {
	public static void main(String[] args) {
		FuncionarioAtendente atendente = new FuncionarioAtendente("Alisson", "999.999.999-99", 9999.9, "Atendente",
				"Suporte", 999.99);
		FuncionarioGerente gerente = new FuncionarioGerente("Anna Julia", "999.999.999-99", 9999.9, "Gerente",
				"Administração", "Carro, Plano de saúde e Vale Alimentação", 9999.9);
		System.out.println("Atendente: " + atendente.getNome() + " - Ajuda de custo: " + atendente.getAjudaDeCusto()
				+ " - Salário: " + atendente.getSalario() + " - CPF: " + atendente.getCpf() + " - Departamento: "
				+ atendente.getDepartamento() + " - Cargo: " + atendente.getCargo());
		System.out.println("Gerente: " + gerente.getNome() + " - Benefícios: " + gerente.getBeneficios() + " CPF: "
				+ gerente.getCpf() + " Departamento: " + gerente.getDepartamento() + " Cargo: " + gerente.getCargo()
				+ " Salário: " + gerente.getSalario());
	}
}