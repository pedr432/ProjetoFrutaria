package br.com.appfrutaria.view;

import java.util.Scanner;
import br.com.appfrutaria.model.*;

public class Atendente {
	
		Scanner los;
		
	public Atendente() {
		los = new Scanner(System.in);
	}
	
	public int menuPrincipal() {
		System.out.println("+====Frutaria======+");
		System.out.println("| 1 - Cadastrar uma Fruta        | ");
		System.out.println("| 2 - Cadastrar uma Verdura   |");		
		System.out.println("|----------------------------------------|");		
		System.out.println("| 3 - Listar Frutas                       |");
		System.out.println("| 4 - Listar Verduras                  |");
		System.out.println("|----------------------------------------|");		
		System.out.println("| 5 - Remover Fruta                    |");
		System.out.println("| 6 - Remover Verdura               |");
		System.out.println("|----------------------------------------|");		
		System.out.println("| 7 - Buscar Fruta                       |");
		System.out.println("| 8 - Buscar Verdura                  |");
		System.out.println("|----------------------------------------|");		
		System.out.println("| 9 - Ver o total de Frutas          |");
		System.out.println("| 10 - Ver o total de Verduras   |");
		System.out.println("|----------------------------------------|");		
		System.out.println("| 0 - Sair                                       |");
		System.out.println("+==============+");
		int opcao = los.nextInt();
		los.nextLine();
		return opcao;
	}
	
	
	
	public String frutaNome() {
		System.out.print("Digite o nome da Fruta >: ");
		return los.nextLine();
	}
		
	public double frutaPreco() {
		System.out.print("Digite um preco para a Fruta >: ");
		return los.nextDouble();
	}
	
	public int frutaQuantidade() {
		System.out.print("Digite a quantidade >: ");
		return los.nextInt();
	}
	
	public double frutaPeso() {
		los.nextLine();
		System.out.print("Digite o tipo da Fruta >: ");
		return los.nextDouble();
	}
	
	
	
	
	public String verduraNome() {
		System.out.print("Digite o nome da Verdura >: ");
		return los.nextLine();
	}
		
	public double verduraPreco() {
		System.out.print("Digite um preco para a Verdura >: ");
		return los.nextDouble();
	}
	
	public int verduraQuantidade() {
		System.out.print("Digite a quantidade >: ");
		return los.nextInt();
	}
	
	public String verduraTipo() {
		los.nextLine();
		System.out.print("Digite o Tipo da Verdura >: ");
		return los.nextLine();
	}
	
	public void visualizarFruta(Fruta fruta) {
		System.out.println("---");
		System.out.println("Nome: "+ fruta.getNome());
		System.out.println("Preco: "+ fruta.getPreco());
		System.out.println("Quantidade: "+ fruta.getQuantidade());
		System.out.println("Peso: "+ fruta.getPeso());
	}
	
	public void visualizarVerdura(Verdura verdura) {
		System.out.println("---");
		System.out.println("Nome >: "+ verdura.getNome());
		System.out.println("Preco >: "+ verdura.getPreco());
		System.out.println("Quantidade >: "+ verdura.getQuantidade());
		System.out.println("Tipo >: "+ verdura.getTipo());
	}
	
	public void visualizarSomaVerdura(int soma) {
		System.out.println("Quantidade de Verduras >: "+ soma);
	}
	
	public void visualizarSomaFruta(int soma) {
		System.out.println("Quantidade de Frutas >: "+ soma);
	}
	
	public String frutaRemover() {
		System.out.print("Digite o nome da Fruta que deseja remover >: ");
		return los.nextLine();
	}
	
	public String verduraRemover() {
		System.out.print("Digite o nome da Verdura que deseja remover >: ");
		return los.nextLine();
	}
	
	public String buscarFruta() {
		System.out.println("Digite a Fruta que deseja buscar >:");
		return los.nextLine();
	}
	
	public String buscarVerdura() {
		System.out.println("Digite a Verdura que deseja buscar >:");
		return los.nextLine();
	}
	
	public void visualizarFrutaRemovida(String nome) {
		System.out.println("A Fruta '"+ nome + "' foi removida.");
	}
	
	public void visualizarVerduraRemovida(String nome) {
		System.out.println("A Verdura '"+ nome + "' foi removida.");
	}
	
	public void menssagemNaoEncontrado(String nome) {
		System.out.println("Não encontrado!!!");
	}
	
	public void finalizarApp() {
		System.out.println("Sistema encerrado!!!");
	}
	
	
	
}
