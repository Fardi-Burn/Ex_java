import java.util.Arrays;

public class Capicuo
{
	public static void main(String[] args)
	{
		int arr[] = {1, 2, 3, 2, 1};
		
		boolean capicuo = true;
		for (int i = 0; i < arr.length / 2 && capicuo; i++)
			{
				int	opuesto = arr[arr.length - 1 - i];
				int auxiliar  = arr[i];
				if (opuesto != auxiliar)
					{
						capicuo = false;
					}
			}
		System.out.println("capicuo: " + capicuo);
				
		
		char str[] = "reconocer".toCharArray();
		boolean palindromo = true;
		for (int i = 0; i < str.length / 2 && palindromo; i++)
		{
			char opuesto = str[str.length - 1 - i];
			char auxiliar  = str[i];
			if (opuesto != auxiliar)
			{
				palindromo = false;
			}
		}
		System.out.println("palindromo: " + palindromo);


		int arr_desordenado[] = {100, 14, 4, 5 ,12 ,87, 33, 90, 57, 34, 25};

		System.out.println(Arrays.toString(arr_desordenado));
		Arrays.sort(arr_desordenado);
		System.out.println(Arrays.toString(arr_desordenado));
	}	
}
