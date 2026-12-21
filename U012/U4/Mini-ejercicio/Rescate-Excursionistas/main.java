public class main 
{
    public static void main(String[] args) 
    {
        Helicoptero heli = new Helicoptero("001HELICOp", 24, 5);
        ZonaRescate zone = new ZonaRescate("ZONA-01", 2, 13);

        heli.RescuePeople(zone);
        System.out.println(heli.toString());
        heli.RescuePeople(zone);
        System.out.println(heli.toString());
        heli.RescuePeople(zone);
        System.out.println(heli.toString());
        heli.RescuePeople(zone);
        ZonaRescate zone2 = new ZonaRescate("ZONA-21", 2, 13);
        heli.RescuePeople(zone2);
    }    
}
