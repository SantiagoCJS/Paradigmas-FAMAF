package namedEntity.entities;

public class City extends Location {
    
    private Country country;
    private boolean isCapital;
    private int population;

    public City(String name, String category, int frequency, Country country, boolean isCapital, int population){
        super(name, category, frequency);
        this.country = country;
        this.isCapital = isCapital;
        this.population = population;
    }
    public Country getCountry(){
        return country;
    }
    public void setCountry(Country country){
        this.country = country;
    }

    public boolean isCapital(){
        return isCapital;
    }
    public void setCapital(boolean isCapital){
        this.isCapital = isCapital;
    }

    public int getPopulation(){
        return population;
    }
    public void setPopulation(int population){
        this.population = population;
    }
}
