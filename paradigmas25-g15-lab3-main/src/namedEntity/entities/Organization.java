package namedEntity.entities;

import namedEntity.NamedEntity;

public class Organization extends NamedEntity {
    private String canonicalForm;
    private int memberCount;
    private String type;

    public Organization(String name, String category, int frequency, String canonicalForm, int memberCount, String type){
        super(name, category, frequency);
        this.canonicalForm = canonicalForm;
        this.memberCount = memberCount;
        this.type = type;
    }

    public String getCanonicalForm(){
        return canonicalForm;
    }

    public void setCanonicalForm(String canonicalForm){
        this.canonicalForm = canonicalForm;
    }

    public int getMemberCount(){
        return memberCount;
    }

    public void setMemberCount(int memberCount){
        this.memberCount = memberCount;
    }

    public String getType(){
        return type;
    }
    
    public void setType(String type){
        this.type = type;
    }

}