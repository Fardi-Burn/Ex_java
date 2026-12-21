public class ZonaRescate
{
    private String  Name;
    private int     Distance_FB;
    private int     Persons_tobeSaved;
    private int     Fuel_needed;
    
    
    
    public ZonaRescate(String name, int distance_FB, int persons_tobeSaved) {
        Name = name;
        Distance_FB = distance_FB;
        Persons_tobeSaved = persons_tobeSaved;
        Fuel_needed = (Distance_FB * 2) * 2;
    }



    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((Name == null) ? 0 : Name.hashCode());
        result = prime * result + Distance_FB;
        result = prime * result + Persons_tobeSaved;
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
        ZonaRescate other = (ZonaRescate) obj;
        if (Name == null) {
            if (other.Name != null)
                return false;
        } else if (!Name.equals(other.Name))
            return false;
        if (Distance_FB != other.Distance_FB)
            return false;
        if (Persons_tobeSaved != other.Persons_tobeSaved)
            return false;
        return true;
    }



    @Override
    public String toString() {
        return "ZonaRescate [Name=" + Name + ", Distance_FB=" + Distance_FB + ", Persons_tobeSaved=" + Persons_tobeSaved
                + "]";
    }



    public String getName() {
        return Name;
    }



    public void setName(String name) {
        Name = name;
    }



    public int getDistance_FB() {
        return Distance_FB;
    }



    public void setDistance_FB(int distance_FB) {
        Distance_FB = distance_FB;
    }



    public int getPersons_tobeSaved() {
        return Persons_tobeSaved;
    }



    public void setPersons_tobeSaved(int persons_tobeSaved) {
        Persons_tobeSaved = persons_tobeSaved;
    }



    public int getFuel_needed() {
        return Fuel_needed;
    }



    public void setFuel_needed(int fuel_needed) {
        Fuel_needed = fuel_needed;
    }

    
    

    
}