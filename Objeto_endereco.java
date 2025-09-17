package aula06_2semestre;

public class Objeto_endereco {

	public static void main(String[] args) {
		Estado estado = new Estado("Santa Catarina", " ,SC");
		Cidade cidade = new Cidade("Balneário Camburiu", estado);
		Endereco endereco = new Endereco("Rua principal", 247, "Jardim Meia-Noite", "1000-000", cidade);

		System.out.println("Endereço: " + endereco.getRua() + ", " + endereco.getNumero());
		System.out.println("Bairro: " + endereco.getBairro());
		System.out.println("CEP: " + endereco.getCep());
		System.out.println("Cidade: " + endereco.getCidade().getNome());
		System.out.println("Estado: " + endereco.getCidade().getEstado().getNome() + endereco.getCidade().getEstado() .getSigla());
	}

}
