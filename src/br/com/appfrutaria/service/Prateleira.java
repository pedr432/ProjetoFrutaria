package br.com.appfrutaria.service;

import br.com.appfrutaria.*;
import br.com.appfrutaria.model.*;
import java.util.List;
import java.util.ArrayList;
import br.com.appfrutaria.view.*;


public class Prateleira {
	List<Fruta> listaFruta;
	List<Verdura> listaVerdura;
		
		public Prateleira() {
			listaFruta = new ArrayList<>();
	}
		
		public void gerenciarPrateleira(int opcao, Atendente atendente){
			switch(opcao) {
				case 1 ->{
					String nome = atendente.frutaNome();
					double preco = atendente.frutaPreco();
					int quantidade = atendente.frutaQuantidade();
					double peso = atendente.frutaPeso();
					
					Fruta frutas = new Fruta(nome, preco, quantidade, peso);
					listaFruta.add(frutas);	
					
				}
				
				case 2 ->{
					String nome = atendente.verduraNome();
					double preco = atendente.verduraPreco();
					int quantidade = atendente.verduraQuantidade();
					String tipo = atendente.verduraTipo();
					
					Verdura verduras = new Verdura(nome, preco, quantidade, tipo);
					listaVerdura.add(verduras);	
					
				}
				
				
				case 3 ->{
					for(Fruta fruta : listaFruta) {
						atendente.visualizarFruta(fruta);
					}
				}
				
				case 4 ->{
					for(Verdura verdura : listaVerdura) {
						atendente.visualizarVerdura(verdura);
					}
				}
				
				case 5 ->{
					String nome = atendente.frutaRemover();
					boolean removido = false;
					
					for(int indice = 0; indice < listaFruta.size(); indice++) {
						if(listaFruta.get(indice).getNome().equalsIgnoreCase(nome)) {
							listaFruta.remove(indice);
							removido = true;
							break;
						}
					}
					
					if(removido) {
						atendente.visualizarFrutaRemovida(nome);
						
					}else {
						atendente.menssagemNaoEncontrado(nome);
					}
				}
				
				case 6 ->{
					String nome = atendente.verduraRemover();
					boolean removido = false;
					
					for(int indice = 0; indice < listaVerdura.size(); indice++) {
						if(listaVerdura.get(indice).getNome().equalsIgnoreCase(nome)) {
							listaVerdura.remove(indice);
							removido = true;
							break;
						}
					}
					
					if(removido) {
						atendente.visualizarVerduraRemovida(nome);
						
					}else {
						atendente.menssagemNaoEncontrado(nome);
					}
				}
				
				case 7 ->{
					String nome = atendente.buscarFruta();
					Fruta escolhida = null;
					
					for(Fruta fruta : listaFruta) {
						if(fruta.getNome().equalsIgnoreCase(nome))
						escolhida = fruta;
						break;
					}
					
					if(escolhida != null) {
						atendente.visualizarFruta(escolhida);
					}else {
						atendente.menssagemNaoEncontrado(nome);
					}
				}
				
				case 8 ->{
					String nome = atendente.buscarVerdura();
					Verdura escolhida = null;
					
					for(Verdura verdura : listaVerdura) {
						if(verdura.getNome().equalsIgnoreCase(nome));
							escolhida = verdura;
							break;
					}
					
					if(escolhida != null) {
						atendente.visualizarVerdura(escolhida);
					}else {
						atendente.menssagemNaoEncontrado(nome);
					}
				}
				
				case 9 ->{
					int soma = 0;
					
					for(Fruta fruta : listaFruta) {
						soma += fruta.getQuantidade();
						
						
					}
					atendente.visualizarSomaFruta(soma);
					break;
				}
				
				case 10 ->{
					int soma = 0;
					
					for(Verdura verdura : listaVerdura) {
						soma += verdura.getQuantidade();
						
						
						
					}
					atendente.visualizarSomaVerdura(soma);
				}
				
			}
		}
}
