package namedEntity.entities;

public class Title extends Person {
    private String canonicalForm;
    private String professional;
    
    public Title(String id, String name, String category, int frequency, String canonicalForm, String professional){
        super(id, name, category, frequency);
        this.canonicalForm = canonicalForm;
        this.professional = professional;
    }
    public String getCanonicalForm(){
        return canonicalForm;
    }
    public void setCanonicalForm(String canonicalForm){
        this.canonicalForm = canonicalForm;
    }
    public String getProfessional(){
        return professional;
    }
    public void setProfessional(String professional){
        this.professional = professional;
    }
}
