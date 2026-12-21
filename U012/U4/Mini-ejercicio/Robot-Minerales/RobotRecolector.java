public class RobotRecolector
{
	private String  Id;
	private int     Energy;
	private int     Max_Energy;
	private int     Max_Storage;
	private int     Storage;

   
   public void GatherOre(Yacimiento ore, int amount)
   {
		if (ore.getOre_Amount() < 1)
		{
			System.out.println("Ore is empty");
			return ;
		}
		if (this.Energy < ore.getEPO() * amount)
		{
			System.out.println("Not enought energy to mine the ore.");
			return ;
		}
		if (this.Storage + amount  > Max_Storage)
		{
			System.out.println("Not enough space for the ore.");
			return ;
		}

		int	real_amount = amount;

		if (amount > ore.getOre_Amount())
		{
			real_amount = ore.getOre_Amount();
		}
		if (Max_Storage < real_amount + this.Storage)
		{
			real_amount = Max_Storage - (real_amount + this.Storage);
		}

		this.setEnergy(Energy - (real_amount * ore.getEPO()));
		this.setStorage(Storage + real_amount);
		ore.setOre_Amount(ore.getOre_Amount() - real_amount);

		System.out.printf("%s has mined %d units of %s ore, losing %d energy%n", this.Id, real_amount, ore.getOre(), real_amount * ore.getEPO());
		return ;
   }
   
   
   
   
   
   
   
   
	public RobotRecolector(String id, int max_Energy, int max_Storage) 
	{
		Id = id;
		Max_Energy = max_Energy;
		Max_Storage = max_Storage;
		Energy = Max_Energy;
		Storage = 0;
	}



	

	@Override
	public String toString() {
		return "RobotRecolector [Id=" + Id + ", Energy=" + Energy + ", Max_Energy=" + Max_Energy + ", Max_Storage="
				+ Max_Storage + ", Storage=" + Storage + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((Id == null) ? 0 : Id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RobotRecolector other = (RobotRecolector) obj;
		if (Id == null) {
			if (other.Id != null)
				return false;
		} else if (!Id.equals(other.Id))
			return false;
		return true;
	}





	public String getId() {
		return Id;
	}

	public void setId(String id) {
		Id = id;
	}

	public int getEnergy() {
		return Energy;
	}

	public void setEnergy(int energy) {
		Energy = energy;
	}

	public int getMax_Energy() {
		return Max_Energy;
	}

	public void setMax_Energy(int max_Energy) {
		Max_Energy = max_Energy;
	}

	public int getMax_Storage() {
		return Max_Storage;
	}

	public void setMax_Storage(int max_Storage) {
		Max_Storage = max_Storage;
	}

	public int getStorage() {
		return Storage;
	}

	public void setStorage(int storage) {
		Storage = storage;
	}

	

	
}
