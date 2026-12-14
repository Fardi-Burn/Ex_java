public class Cancion 
{
	private String titulo;
	private String artista;
	private String duracion;
	private int		publica;
	

	
	

	@Override
	public String toString()
	{
		return "Cancion [titulo=" + titulo + ", artista=" + artista + ", duracion=" + duracion + "]";
	}

	public Cancion(String titulo, String artista) 
	{
		this.titulo = titulo;
		this.artista = artista;
	}

	public Cancion(String titulo, String artista, String duracion) 
	{
		this.titulo = titulo;
		this.artista = artista;
		this.duracion = duracion;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cancion other = (Cancion) obj;
		if (titulo == null) {
			if (other.titulo != null)
				return false;
		} else if (!titulo.equals(other.titulo))
			return false;
		if (artista == null) {
			if (other.artista != null)
				return false;
		} else if (!artista.equals(other.artista))
			return false;
		if (duracion == null) {
			if (other.duracion != null)
				return false;
		} else if (!duracion.equals(other.duracion))
			return false;
		return true;
	}

	public String getArtista() {
		return artista;
	}

	public String getDuracion() {
		return duracion;
	}
	public int getPublica() {
		return publica;
	}
	public String getTitulo() 
	{
		return titulo;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((titulo == null) ? 0 : titulo.hashCode());
		result = prime * result + ((artista == null) ? 0 : artista.hashCode());
		result = prime * result + ((duracion == null) ? 0 : duracion.hashCode());
		return result;
	}
	public void setArtista(String artista) {
		this.artista = artista;
	}
	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}
	public void setPublica(int publica) {
		this.publica = publica;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	
}
