
public class NaveEspacial
{
    private String  Name;
    private int     Shield_SS;
    private int     Health_SS;
    
    
    
    
    
    
    public NaveEspacial(String name, int shield_SS, int health_SS) 
    {
        Name = name;
        Shield_SS = shield_SS;
        Health_SS = health_SS;
    }

    @Override
    public boolean equals(Object obj) 
    {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        NaveEspacial other = (NaveEspacial) obj;
        if (Name == null) {
            if (other.Name != null)
                return false;
        } else if (!Name.equals(other.Name))
            return false;
        return true;
    }

    public int getHealth_SS() 
    {
        return Health_SS;
    }


    public String getName() 
    {
        return Name;
    }

    public int getShield_SS() 
    {
        return Shield_SS;
    }

    @Override
    public int hashCode() 
    {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((Name == null) ? 0 : Name.hashCode());
        return result;
    }
    
    public void setHealth_SS(int health_SS) {
        Health_SS = health_SS;
    }
    public void setName(String name) {
        Name = name;
    }
    public void setShield_SS(int shield_SS) {
        Shield_SS = shield_SS;
    }
    @Override
    public String toString() {
        return "NaveEspacial [Name=" + Name + ", Shield_SS=" + Shield_SS
                + ", Health_SS=" + Health_SS + "]";
    }

    

}
