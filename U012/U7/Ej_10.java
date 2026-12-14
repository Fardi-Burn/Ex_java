import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ej_10 
{
	public static void main(String[] args) 
	{
		Random	ram = new Random();
		Scanner	input = new Scanner(System.in);
		int		arr[] = new int[20];

		for (int i = 0; i < arr.length; i++)
		{
			arr[i] = ram.nextInt(1, 100);
		}
		System.out.println(Arrays.toString(arr));


		System.out.printf("Inserte numero: ");
		int	found = -1;
		int num = Integer.parseInt(input.nextLine());
		for (int i = 0; i < arr.length && found == -1; i++)
		{
			if (num == arr[i])
				found = i;
		}
		if (found != -1)
			System.out.println("Numero encontrado!!! -> " + found);
		else
			System.out.println("No coincide el numero!");
		input.close();
		return ;
	
	}	
}
