import java.util.Arrays;
import java.util.Random;

public class Ej_09 
{
	public static void main(String[] args) 
	{
		Random	ram = new Random();
		int		arr[] = new int[20];

		for (int i = 0; i < arr.length; i++)
		{
			arr[i] = ram.nextInt(-50, 50);
		}

		int	positive = 0;
		int negative = 0;
		int	zero = 0;
		for (int i = 0; i < arr.length; i++)
		{
			if (arr[i] > 0)
				positive++;
			else if (arr[i] < 0)
				negative++;
			else
				zero++;
		}
		System.out.println(Arrays.toString(arr));
		System.out.printf("Positivos: %d%n Negativos: %d%n Ceros: %d%n", positive, negative, zero);
		return ;
	}	
}
