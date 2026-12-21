
public class main 
{
    public static void main(String[] args) 
    {
        NaveEspacial ship = new NaveEspacial("Alcon-sinHache", 10, 10);

        TorretaDefensiva turret = new TorretaDefensiva("Torreta1", 6, 4);

        turret.ShootSpaceShip(ship);
        turret.ShootSpaceShip(ship);
        turret.ShootSpaceShip(ship);
        turret.ShootSpaceShip(ship);
        turret.ShootSpaceShip(ship);
        
    }    
}
