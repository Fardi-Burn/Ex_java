public class Mercader 
{
	private String	name;
	private int		coins;
	private int		n_potions;
	private int		p_potions;
	private int		HP_potion = 20;
	
	public Mercader(String name, int coins, int n_potions, int p_potions) 
	{
		this.name = name;
		this.coins = coins;
		this.n_potions = n_potions;
		this.p_potions = p_potions;
	}

	public Mercader(String name, int coins, int n_potions, int p_potions, int hP_potion)
	{
		this.name = name;
		this.coins = coins;
		this.n_potions = n_potions;
		this.p_potions = p_potions;
		HP_potion = hP_potion;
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

	public int getN_potions() 
	{
		return n_potions;
	}

	public void setN_potions(int n_potions) 
	{
		this.n_potions = n_potions;
	}

	public int getP_potions() 
	{
		return p_potions;
	}

	public void setP_potions(int p_potions) 
	{
		this.p_potions = p_potions;
	}
	
	public int getHP_potion() 
	{
		return HP_potion;
	}

	public void setHP_potion(int hP_potion) 
	{
		HP_potion = hP_potion;
	}




	// 
	public void Sell_Potions(Personaje player)
	{
		if (this.p_potions > 0)
		{
			if (player.getCoins() > this.p_potions)
			{
				System.out.printf("%s bought a potions for %d", player.getName(), this.p_potions);
				player.DecreaseCoins(this.p_potions);
				player.IncreaseHealth(this.HP_potion);
				this.IncrementCoins(this.p_potions);
				this.p_potions--;			
			}
			else
			{
				System.out.printf("%s doesnt have enough coins to buy the potion!!!%n", player.getName());
				return ;
			}
		}
		else
		{
			System.out.printf("%s doesnt have potions to sell!!!%n", this.name);

			return ;
		}
	}

	public void IncrementCoins(int amount)
	{
		this.coins += amount;
	}


	
}
