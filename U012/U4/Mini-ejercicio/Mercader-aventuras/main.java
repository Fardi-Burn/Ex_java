public class main 
{
	public static void main(String[] args)
	{
		try
		{

			Personaje p1 = new Personaje("Antonio", 100, 50);
			Personaje p2 = new Personaje("Joselito", 5, 99);
			Personaje p3 = new Personaje("Juan", 51, 1);
			
			Mercader mer = new Mercader("Mercader", 0, 5, 10, 20);
			

			// p1
			mer.Sell_Potions(p1);
			mer.Sell_Potions(p1);
			mer.Sell_Potions(p1);
			mer.Sell_Potions(p1);
			// p2
			mer.Sell_Potions(p2);
			mer.Sell_Potions(p2);
			// p3
			mer.Sell_Potions(p3);
			mer.Sell_Potions(p3);
			mer.Sell_Potions(p3);
			mer.Sell_Potions(p3);
			mer.Sell_Potions(p3);

			System.out.println("Seller has " + mer.getCoins() + " coins.");

		}
		catch (Exception e)
		{
			System.out.println(e.getLocalizedMessage());
		}


	
	}
}
