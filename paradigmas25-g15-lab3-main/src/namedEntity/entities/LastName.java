package namedEntity.entities;

public class LastName extends Person {

    private String canonicalForm;
    private String origin;

    public LastName(String id, String name, String category, int frequency, String canonicalForm, String origin){
        super(id, name, category, frequency);
        this.canonicalForm = canonicalForm;
        this.origin = origin;
    }
    public String getCanonicalForm(){
        return canonicalForm;
    }
    public void setCanonicalForm(String canonicalForm){
        this.canonicalForm = canonicalForm;
    }
    public String getOrigin(){
        return origin;
    }
    public void setOrigin(String origin){
        this.origin = origin;
    }
}