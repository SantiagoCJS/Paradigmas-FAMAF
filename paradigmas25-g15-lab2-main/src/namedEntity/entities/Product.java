package namedEntity.entities;

import namedEntity.NamedEntity;

public class Product extends NamedEntity {
    private String commercialName;
    private String producer;

    public Product(String name, String category, int frequency, String commercialName, String producer){
        super(name, category, frequency);
        this.commercialName = commercialName;
        this.producer = producer;
    }
    public String getCommercialName(){
        return commercialName;
    }
    public void setCommercialName(String commercialName){
        this.commercialName = commercialName;
    }

    public String getProducer(){
        return producer;
    }
    public void setProducer(String producer){
        this.producer = producer;
    }
}
