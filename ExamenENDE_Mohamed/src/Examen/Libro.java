package Examen;

public class Libro {

	public String titulo;
	public String autor;
	public String isbn;
	public boolean prestado;
	
<<<<<<< HEAD
	
	/**
	 * 
	 * @param titulo	Inicializa el titulo del libro
	 * @param autor		Inicializa el autor del libro
	 * @param isbn		Inicializa el isbn del libro
	 * @param prestado	Inicializa el prestado del libro
	 * 
	 * @author mamalimans
	 */
=======
>>>>>>> 6f028b5b649785fcb4891d40e5937eabe98e4001
	public Libro(String titulo, String autor, String isbn, boolean prestado) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.isbn = isbn;
		this.prestado = prestado;
	}
	
<<<<<<< HEAD
	/**
	 * 
	 * @return	Devuelve el titulo
	 * @author mamalimans
	 */

	public String getTitulo() {
		return titulo;
	}
	
	/**
	 * 
	 * @param titulo 	Inicializa el titulo como "titulo"
	 * @author mamalimans
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	/**
	 * 
	 * @return	Devuelve el nombre de autor
	 * @author mamalimans
	 */
	public String getAutor() {
		return autor;
	}
	
	/**
	 * 
	 * @param autor		Inicializa el nombre del autor como "autor"
	 * @author mamalimans
	 */
	public void setAutor(String autor) {
		this.autor = autor;
	}
	
	/**
	 * 
	 * @return	Devuelve el isbn del libro
	 * @author mamalimans
	 */
	public String getIsbn() {
		return isbn;
	}
	
	/**
	 * 
	 * @param isbn		Inicializa el isbn del libro como "isbn"
	 * @author mamalimans
	 */
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	/**
	 * 
	 * @return	Devuelve si el libro fue prestado o no
	 * @author mamalimans
	 */
	public boolean isPrestado() {
		return prestado;
	}
	public void setPrestado(boolean prestado) {
		this.prestado = prestado;
	}

	/**
	 * @return	Devuelve la información del libro completa
	 * @author mamalimans
	 */
	@Override
	public String toString() {
		return "Libro [titulo=" + titulo + ", autor=" + autor + ", isbn=" + isbn + ", prestado=" + prestado + "]";
	}
	
=======
>>>>>>> 6f028b5b649785fcb4891d40e5937eabe98e4001
	
	
}
