
public class TorretaDefensiva
{
    private String  ID;
    private int     Potency;
    private int     Ammo_c;
    
    
    
    public void ShootSpaceShip(NaveEspacial ship)
    {
        if (this.Ammo_c < 1)
        {
            System.out.println("No ammo to shoot!");
            return ;
        }
        if (ship.getHealth_SS() <= 0)
        {
            System.out.println("Ship already destroyed!");
            return ;
        }

        int dmg = this.Potency;

        if (ship.getShield_SS() > 0 && ship.getShield_SS() - dmg < 1)
        {   
            System.out.printf("Defense Turret deal %d dmg to the shield", ship.getShield_SS());
            ship.setShield_SS(ship.getShield_SS() - dmg);
            dmg = ship.getShield_SS() * -1;
            System.out.printf(" and the Space Ship received %d dmg!%n", dmg);
            ship.setHealth_SS(ship.getHealth_SS() - dmg);
            ship.setShield_SS(0);
            this.Ammo_c--;
        }
        else if (ship.getShield_SS() > 0)
        {
            ship.setShield_SS(ship.getShield_SS() - dmg);
            System.out.printf("Defense Turret deal %d dmg to the shield.%n", dmg);
            this.Ammo_c--;
        }
        else if (ship.getHealth_SS() > 0)
        {
            System.out.printf("Defense Turret deal %d dmg to the ship.%n", dmg);
            ship.setHealth_SS(ship.getHealth_SS() - dmg);
            this.Ammo_c--;
        }

        if (ship.getHealth_SS() < 1)
        {
            System.out.printf("%s has been destroyed!!!%n", ship.getName());
        }
        return ;
    }

    
    public TorretaDefensiva(String iD, int potency, int ammo_c) {
        ID = iD;
        Potency = potency;
        Ammo_c = ammo_c;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((ID == null) ? 0 : ID.hashCode());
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
        TorretaDefensiva other = (TorretaDefensiva) obj;
        if (ID == null) {
            if (other.ID != null)
                return false;
        } else if (!ID.equals(other.ID))
            return false;
        return true;
    }
    public String getID() {
        return ID;
    }
    public void setID(String iD) {
        ID = iD;
    }
    public int getPotency() {
        return Potency;
    }
    public void setPotency(int potency) {
        Potency = potency;
    }
    public int getAmmo_c() {
        return Ammo_c;
    }
    public void setAmmo_c(int ammo_c) {
        Ammo_c = ammo_c;
    }


    @Override
    public String toString() {
        return "TorretaDefensiva [ID=" + ID + ", Potency=" + Potency + ", Ammo_c=" + Ammo_c + "]";
    }

    
    
    
    
}
