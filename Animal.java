package aula06_2semestre;

public abstract class Animal {

	private String nome;
	private String cor;
	private String tamanho;
	private String peso;
	private String raca;

	public Animal(String nome, String cor, String tamanho, String peso, String raca) {

		this.nome = nome;
		this.cor = cor;
		this.tamanho = tamanho;
		this.peso = peso;
		this.raca = raca;
	}

	public void exibirAnimal() {
		System.out.println(nome);
		System.out.println(cor);
		System.out.println(tamanho);
		System.out.println(peso);
		System.out.println(raca);

	}

}