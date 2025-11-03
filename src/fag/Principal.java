package fag;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Livro;

public class Principal {

	static List<Livro> lista = new ArrayList<>();
	public static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		popularLista();
		mostrarMenu();
	}

	public static void popularLista() {
		Livro livroUm = new Livro("O pequeno principe", 96, "Antonie de Saint-Exupéry");
		Livro livroDois = new Livro("O hobbit", 336, "J.R.R Tolkien");
		Livro livroQuatro = new Livro("O hobbit 2", 336, "J.R.R Tolkien");
		Livro livroTres = new Livro("O Último Desejo, The Witcher", 320, "Andrzej Sapkowski");
		lista.add(livroUm);
		lista.add(livroDois);
		lista.add(livroTres);
		lista.add(livroQuatro);
	}

	public static void mostrarMenu() {
		int escolha = 0;
		System.out.println("------------------- Bem Vindo -------------------");
		do {
			System.out.println("\n------------------- Menu -------------------");
			System.out.println("1 - Consultar Livros!");
			System.out.println("2 - Cadastrar Livro!");
			System.out.println("3 - Remover Livro!");
			System.out.println("4 - Editar Livro!");
			System.out.println("5 - Procurar Livro por titulo!");
			System.out.println("6 - Procurar Livro por autor!");
			System.out.println("0 - Sair!");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolha(escolha);
		} while (escolha != 0);
	}

	public static void validarEscolha(int escolha) {
		switch (escolha) {
		case 1:
			mostrarLista();
			break;
		case 2:
			cadastrarLivro();
			break;
		case 3:
			removerLivro();
			break;
		case 4:
			editarLivro();
			break;
		case 5:
			procurarLivro();
			break;
		case 6:
			procurarLivroPorAutor();
			break;
		case 0:
			System.out.println("Muito obrigado por utilizar o sistema!");
			break;
		default:
			System.out.println("Selecione uma opção válida!");
			break;
		}
	}

	private static void procurarLivroPorAutor() {
		System.out.println("Informe o nome do autor desejado: ");
		String escolha = scan.nextLine().toUpperCase();
		boolean localizado = false;
		for (Livro livro : lista) {
			if(livro.getAutor().toUpperCase().equals(escolha)) {
				System.out.printf("%d - ", lista.indexOf(livro) + 1);
				livro.mostrarResumo();
				localizado = true;
			}
		}
		if(!localizado) {
				System.out.println("O livro informado não foi localizado!");
		}
	}

	private static void procurarLivro() {
		System.out.println("Informe o nome do livro desejado: ");
		String escolha = scan.nextLine().toUpperCase();
		boolean localizado = false;
		for (Livro livro : lista) {
			if(livro.getTitulo().toUpperCase().equals(escolha)) {
				livro.mostrarResumo();
				System.out.println("O livro está localizado na posição: "+  (lista.indexOf(livro)+1));
				localizado = true;
			}
		}
		if(!localizado) {
				System.out.println("O livro informado não foi localizado!");
		}
		
	}

	private static void editarLivro() {
		mostrarLista();
		System.out.println("Escolha o livro que deseja editar ");
		System.out.println("Digite 0 para cancelar: ");
		int escolha = scan.nextInt();
		scan.nextLine();
		if (escolha == 0) {
			return;
		}
		if (lista.size() >= escolha && escolha > 0) {
			mostrarMenuEdicao();
			int escolhaEdicao = scan.nextInt();
			scan.nextLine();
			if (escolhaEdicao > 3 || escolhaEdicao < 0) {
				System.out.println("Escolha uma opção válida: ");
				editarLivro();
			} else {
				alterarDados(escolhaEdicao, escolha);
			}

		}
	}

	private static void alterarDados(int escolhaEdicao, int escolha) {
		if (escolhaEdicao == 1) {
			System.out.println("Informe o título: ");
			lista.get(escolha - 1).setTitulo(scan.nextLine());
		} else if (escolhaEdicao == 2) {
			System.out.println("Informe o Autor: ");
			lista.get(escolha - 1).setAutor(scan.nextLine());
		} else if (escolhaEdicao == 3) {
			System.out.println("Informe a página: ");
			int paginas = scan.nextInt();
			scan.nextLine();
			lista.get(escolha - 1).setPaginas(paginas);
		}
		System.out.println("Livro alterado com sucesso! ");
	}

	private static void mostrarMenuEdicao() {
		System.out.println("Selecione uma opção para editar: ");
		System.out.println("1 - Titulo");
		System.out.println("2 - Autor");
		System.out.println("3 - Páginas");
	}

	private static void cadastrarLivro() {
		Livro livro = new Livro();
		System.out.println("Informe o titulo do livro: ");
		livro.setTitulo(scan.nextLine());
		System.out.println("Informe o autor do livro: ");
		livro.setAutor(scan.nextLine());
		System.out.println("Informe o Número de páginas do livro: ");
		livro.setPaginas(scan.nextInt());
		scan.nextLine();
		lista.add(livro);
		System.out.println("Livro adicionado com sucesso!");

	}

	public static void mostrarLista() {
		System.out.println("\n");
		for (Livro livro : lista) {
			System.out.printf("%d - ", lista.indexOf(livro) + 1);
			livro.mostrarResumo();
		}
		if (lista.size() == 0) {
			System.out.println("Lista está vazia!");
		}
	}

	public static void removerLivro() {
		mostrarLista();
		System.out.println("Escolha o livro que deseja remover ");
		System.out.println("Digite 0 para cancelar: ");
		int escolha = scan.nextInt();
		scan.nextLine();
		if (escolha == 0) {
			return;
		}
		if (lista.size() >= escolha && escolha > 0) {
			lista.remove(escolha - 1);
			System.out.println("Livro removido com sucesso!");
		} else {
			System.out.println("Escolha uma opção válida!");
			removerLivro();
		}

	}

}
