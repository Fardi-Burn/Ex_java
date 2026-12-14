public class main
{
	public static void main(String[] args) 
	{
		VehiculoElectrico	car = new VehiculoElectrico("1234ABC", 1000, 500);
		EstacionRecarga		station = new EstacionRecarga(1000, 0.5);

		// System.out.println("/////////////Informacion coche");
		// System.out.println(car.toString());
		// System.out.println("/////////////Informaicon estacion");
		// System.out.println(station.toString());

		System.out.println();
		station.RechargeCar(car, 200);
		station.RechargeCar(car, 200);
		station.RechargeCar(car, 500);
		station.RechargeCar(car, 500);
		System.out.println();
		
		
		// System.out.println("/////////////Informacion coche");
		// System.out.println(car2.toString());
		// System.out.println("/////////////Informaicon estacion");
		// System.out.println(station2.toString());
		VehiculoElectrico	car2 = new VehiculoElectrico("1234ABC", 1000, 500);
		EstacionRecarga		station2 = new EstacionRecarga(100, 0.5);

		System.out.println("Caso poca bateria en la estacion.");

		// System.out.println("/////////////Informacion coche");
		// System.out.println(car2.toString());
		// System.out.println("/////////////Informaicon estacion");
		// System.out.println(station2.toString());

		System.out.println();
		station2.RechargeCar(car2, 200);
		station2.RechargeCar(car2, 200);
		station2.RechargeCar(car2, 500);
		station2.RechargeCar(car2, 500);
		System.out.println();
		
		
		// System.out.println("/////////////Informacion coche");
		// System.out.println(car2.toString());
		// System.out.println("/////////////Informaicon estacion");
		// System.out.println(station2.toString());
	}	
}
