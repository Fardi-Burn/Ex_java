
public class main 
{
	public static void main(String[] args) 
	{
		Cancion song = new Cancion("nombre", "Artista");

		Cancion song2 = song;

		System.out.println(song.equals(song2));

		song.setArtista("cancna");
		
		System.out.println(song2);
		System.out.println(song.getTitulo());
	}
	
	
}
