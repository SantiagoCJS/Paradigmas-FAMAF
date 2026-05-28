package namedEntity.entities;

import namedEntity.NamedEntity;

public class Person extends NamedEntity {
    private String id;

    public Person(String id, String name, String category, int frequency){
        super(name, category, frequency);
        this.id = id;
    }

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }
}