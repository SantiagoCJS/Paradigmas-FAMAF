package namedEntity.entities;

public class Address extends Location {

    private City city;
    
    public Address(String name, String category, int frequency, City city){
        super(name, category, frequency);
        this.city = city;
    }
    public City getCity(){
        return city;
    }
    public void setCity(City city){
        this.city = city;
    }
}
