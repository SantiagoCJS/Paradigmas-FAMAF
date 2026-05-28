package namedEntity.entities;

public class Name extends Person {
    private String canonicalForm;   
    private String origin;
    private String[] alternativeForms;

    public Name(String id, String name, String category, int frequency, String canonicalForm, String origin, String[] alternativeForms){
        super(id, name, category, frequency);
        this.canonicalForm = canonicalForm;
        this.origin = origin;
        this.alternativeForms = alternativeForms;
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

    public String[] getAlternativeForms(){
        return alternativeForms;
    }
    public void setAlternativeForms(String[] alternativeForms){
        this.alternativeForms = alternativeForms;
    }

}
