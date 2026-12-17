public class Personaje 
{
	private String		name;
	private int			coins;
	private int			HP;
	final private int	HP_max = 100;
	
	
	public Personaje(String name, int coins, int HP) throws Exception 
	{
		this.name = name;
		this.coins = coins;
		if (HP > HP_max || HP < 1)
			throw new Exception("Error in health parameter!!!");
		else
			this.HP = HP;
	}

	public void DecreaseCoins(int amount)
	{
		this.coins -= amount;
	}

	public void IncreaseHealth(int amount)
	{
		if (HP == HP_max)
		{
			System.out.printf("Already at full health%n");
			return ;
		}
		int	temp = amount;
		if (HP + amount > HP_max)
			temp = HP + amount - HP_max;
		System.out.printf("%s (HP now %d HP) has health for %d HP!!! (Potion recovers %d HP) %n", name, HP,  temp, amount);
		HP += temp;
	}



	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public int getCoins() 
	{
		return coins;
	}

	public void setCoins(int coins) 
	{
		this.coins = coins;
	}

	public int getHP() 
	{
		return HP;
	}

	public void setHP(int hP) 
	{
		HP = hP;
	}

	
}
