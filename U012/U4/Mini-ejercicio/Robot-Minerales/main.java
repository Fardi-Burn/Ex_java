public class main 
{
    public static void main(String[] args)
    {
        RobotRecolector r1 = new RobotRecolector("Carlitos-01", 300, 50);
        Yacimiento  ore1 = new Yacimiento("Cobre", 60, 2);
        
        r1.GatherOre(ore1, 20);
        r1.GatherOre(ore1, 20);
        r1.GatherOre(ore1, 10);
        r1.GatherOre(ore1, 10);

        System.out.println(r1.toString());

        r1.setMax_Storage(1000);
        ore1.setOre_Amount(1000);
        r1.GatherOre(ore1, 101);
    }    
}
