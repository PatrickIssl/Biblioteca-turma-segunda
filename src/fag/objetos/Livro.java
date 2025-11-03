package fag.objetos;

import fag.Principal;

public class Livro {

	private String titulo;
	private int paginas;
	private String autor;
	
	public Livro() {
	}

	public Livro(String titulo, int paginas, String autor) {
		setTitulo(titulo);
		setPaginas(paginas);
		setAutor(autor);
	}


	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if( titulo != null && !titulo.isBlank()) {
			this.titulo = titulo;
		}else {
			System.out.println("Informe um Titulo Válido: ");
			setTitulo(Principal.scan.nextLine());
		}
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		if(paginas > 0) {
			this.paginas = paginas;
		}else {
			System.out.println("Informe um número de páginas válido: ");
			int escolha = Principal.scan.nextInt();
			Principal.scan.nextLine();
			setPaginas(escolha);
			
		}
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		if( autor != null && !autor.isBlank()) {
			this.autor = autor;
		}else {
			System.out.println("Informe um nome de Autor válido: ");
			setAutor(Principal.scan.nextLine());
		}
	}
	
	public void mostrarResumo() {
		System.out.printf("Titulo: %s, Qtd.Páginas: %d, Autor: %s\n",titulo, paginas, autor);
	}
	

}
