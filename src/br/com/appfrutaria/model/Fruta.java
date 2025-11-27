package br.com.appfrutaria.model;

public class Fruta extends Produto {

	private double peso;
	static int totalItens;
	
	
		public Fruta() {
			super();
			this.peso =0.0;
			totalItens++;
		}
	
		public Fruta(String nome, double preco, int quantidade, double peso) {
			
			super(nome, preco, quantidade);
			this.peso = peso;
			Fruta.totalItens++;
		}
		
		public double getPeso() {
			return peso;
		}
		
		public void setPeso(double peso) {
			this.peso = peso;
		}
		
}

	
