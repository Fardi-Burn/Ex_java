public class Helicoptero
{
    private String  ID;
    private int     Fuel;
    private int     Max_Persons;
    private int     Persons_Saved;
    
    
    
    public void RescuePeople(ZonaRescate zone)
    {
        if (zone.getPersons_tobeSaved() < 1)
        {
            System.out.println("Rescue zone is empty");
            return ;
        }
        if (zone.getFuel_needed() > this.Fuel)
        {
            System.out.println("Not enough fuel for the trip.");
            return ;
        }
        
        int real_saved = Math.min(zone.getPersons_tobeSaved(), Max_Persons);
        
        System.out.printf("%s is going to %s to rescue %d people using %d liters of fuel (%d kms)%n", ID, zone.getName(), real_saved, zone.getFuel_needed(), zone.getDistance_FB());
        Fuel = Fuel - zone.getFuel_needed();
        zone.setPersons_tobeSaved(zone.getPersons_tobeSaved() - real_saved);
        Persons_Saved = Persons_Saved + real_saved;
        return ;
    }    
    
    
    
    
    
    public Helicoptero(String iD, int fuel, int max_Persons)
    {
        ID = iD;
        Fuel = fuel;
        Max_Persons = max_Persons;
        Persons_Saved = 0;

    }


    @Override
    public String toString() {
        return "Helicoptero [ID=" + ID + ", Fuel=" + Fuel + ", Max_Persons=" + Max_Persons + ", Persons_Saved="
                + Persons_Saved + "]";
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
        Helicoptero other = (Helicoptero) obj;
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


    public int getFuel() {
        return Fuel;
    }


    public void setFuel(int fuel) {
        Fuel = fuel;
    }


    public int getMax_Persons() {
        return Max_Persons;
    }


    public void setMax_Persons(int max_Persons) {
        Max_Persons = max_Persons;
    }


    public int getPersons_Saved() {
        return Persons_Saved;
    }


    public void setPersons_Saved(int persons_Saved) {
        Persons_Saved = persons_Saved;
    }

    

    
}