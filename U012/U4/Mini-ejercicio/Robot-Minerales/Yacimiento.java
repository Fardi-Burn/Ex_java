public class Yacimiento
{
    private String  Ore;
    private int     Ore_Amount;
    private int     EPO; // Energy Per Ore
    
    
    
    
    
    public Yacimiento(String ore, int ore_Amount, int ePO) {
        Ore = ore;
        Ore_Amount = ore_Amount;
        EPO = ePO;
    }

    @Override
    public String toString() {
        return "Yacimiento [Ore=" + Ore + ", Ore_Amount=" + Ore_Amount + ", EPO=" + EPO + "]";
    }

    public String getOre() {
        return Ore;
    }

    public void setOre(String ore) {
        Ore = ore;
    }

    public int getOre_Amount() {
        return Ore_Amount;
    }

    public void setOre_Amount(int ore_Amount) {
        Ore_Amount = ore_Amount;
    }

    public int getEPO() {
        return EPO;
    }
    
    public void setEPO(int ePO) {
        EPO = ePO;
    }
    
    
}
