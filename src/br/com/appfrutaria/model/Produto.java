package br.com.appfrutaria.model;

public class Produto {
	
	protected String nome;
	protected double preco;
	protected int quantidade;
	
		public Produto() {
			this.nome = " ";
			this.preco = 0.0;
			this.quantidade = 0;
		}
		
			public Produto(String nome, double preco, int quantidade) {
				this.nome = nome;
				this.preco = preco;
				this.quantidade = quantidade;
			}
			
			public String getNome() {
				return nome;
			}
			
			public double getPreco() {
				return preco;
			}
			
			public int getQuantidade() {
				return quantidade;
			}
			
			public void setNome(String nome) {
				this.nome = nome;
			}
			
			public void setPreco(double preco) {
				this.preco = preco;
			}
			
			public void setQuantidade(int quantidade) {
				this.quantidade = quantidade;
			}
	
	
}
