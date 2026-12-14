public class VehiculoElectrico
{
	private String	plate;
	// Se mide  en Amperios hora 
	private int		max_battery;
	// Se mide en kWh, existe formula que relacion Amperios hora con kWh
	private int		battery;
	private int 	Volt = 400;
	
	
	

	
	@Override
	public String toString() 
	{
		return "VehiculoElectrico [plate=" + plate + ", max_battery=" + max_battery + ", battery=" + battery + "]";
	}

	public VehiculoElectrico(String plate, int max_battery) 
	{
		this.plate = plate;
		this.max_battery = max_battery;
	}

	public VehiculoElectrico(String plate, int max_battery, int battery) 
	{
		this.plate = plate;
		this.max_battery = max_battery;
		this.battery = battery;
	}

	public void addBattery(int energy)
	{
		this.battery += energy;
		if (this.battery > this.max_battery)
			this.battery = this.max_battery;
	}

	// Dont use
	public int getMaximumBatteryKWH()
	{
		return ((this.max_battery * Volt) / 1000);
	}
	
	// Getters and Setters
	
	public String getPlate() 
	{
		return plate;
	}
	
	public void setPlate(String plate) 
	{
		this.plate = plate;
	}
	
	public int getMax_battery() 
	{
		return max_battery;
	}
	
	public void setMax_battery(int max_battery) 
	{
		this.max_battery = max_battery;
	}
	
	public int getBattery() 
	{
		return battery;
	}
	
	public void setBattery(int battery) 
	{
		if (battery >= this.max_battery)
			this.battery = this.max_battery;
		this.battery = battery;
	}



	@Override
	public int hashCode()
	{
		final int prime = 31;
		int result = 1;
		result = prime * result + ((plate == null) ? 0 : plate.hashCode());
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
		VehiculoElectrico other = (VehiculoElectrico) obj;
		if (plate == null) {
			if (other.plate != null)
				return false;
		} else if (!plate.equals(other.plate))
			return false;
		return true;
	}

}
