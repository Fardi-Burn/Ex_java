import java.util.Scanner;
import java.util.UUID;

public class EstacionRecarga
{
	private UUID	id;
	private int		avaible_battery;
	private double	price_kWh;
	

	// Constructors

	public EstacionRecarga(int avaible_battery, double price_kWh)
	{
		this.id = UUID.randomUUID();
		this.avaible_battery = avaible_battery;
		this.price_kWh = price_kWh;
	}

	public void RechargeCar(VehiculoElectrico car, int energy)
	{
		Scanner	input = new Scanner(System.in);
		boolean	not_enought = false;
		boolean	recharge = true;
		int		temp_energy = energy;
		int		temp2_energy = energy;

		if (this.avaible_battery == 0)
		{
			System.out.println("No energy avaible.");
			return ;
		}
		if (car.getBattery() >= car.getMax_battery())
		{
			System.out.println("Car already at maximun capacity.");
			return ;
		}

		if (energy + car.getBattery() > car.getMax_battery())
		{
			temp_energy = energy - (car.getBattery() + energy - car.getMax_battery());
			System.out.printf("Too much energy requested (%d kWh), change amount to the maximum capacity avaible (%d kWh)%n", energy, temp_energy);
		} 

		if (temp_energy > this.avaible_battery)
		{
			not_enought = true;
			temp_energy = this.avaible_battery;	
		}
		
		if (not_enought)
		{
			System.out.printf("Not enough energy (%d kWh) avaible, only (%d kWh)%n", temp2_energy, this.getAvaible_battery());
			System.out.printf("Do you still want to charge for: (%d kWh) amount? [Y/n]%n", temp_energy);
			String str = input.nextLine();
			if (str.toLowerCase().equals("n") || str.toLowerCase().equals("no"))
			{
				recharge = false;
				System.out.println("Option decline. Finishig operation.");
				return ;
			}
		}
		System.out.printf("Operation accepted price %.2f $ . Starting operation.%n", price_kWh * temp_energy);

		this.avaible_battery -= temp_energy;
		car.addBattery(temp_energy);
	}

	
	@Override
	public String toString()
	{
		return "EstacionRecarga [id=" + id + ", avaible_battery=" + avaible_battery + ", price_kWh=" + price_kWh + "]";
	}

	// Setter and Getters
	public UUID getId() 
	{
		return id;
	}
	public void setId(UUID id) 
	{
		this.id = id;
	}
	public int getAvaible_battery() 
	{
		return avaible_battery;
	}
	public void setAvaible_battery(int avaible_battery) 
	{
		this.avaible_battery = avaible_battery;
	}
	public double getPrice_kWh() 
	{
		return price_kWh;
	}
	public void setPrice_kWh(int price_kWh) 
	{
		this.price_kWh = price_kWh;
	}

	public void setPrice_kWh(double price_kWh) {
		this.price_kWh = price_kWh;
	}

	
}
