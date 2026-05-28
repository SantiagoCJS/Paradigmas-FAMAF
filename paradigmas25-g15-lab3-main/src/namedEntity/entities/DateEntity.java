package namedEntity.entities;

import java.time.LocalDate;
import namedEntity.NamedEntity;

public class DateEntity extends NamedEntity {
    private LocalDate preciseDate;
    private String canonicalForm;  

    public DateEntity(String name, String category, int frequency, LocalDate preciseDate, String canonicalForm){
        super(name, category, frequency);
        this.preciseDate = preciseDate;
        this.canonicalForm = canonicalForm;
    }
    public LocalDate getPreciseDate(){
        return preciseDate;
    }
    public void setPreciseDate(LocalDate preciseDate){
        this.preciseDate = preciseDate;
    }

    public String getCanonicalForm(){
        return canonicalForm;
    }
    public void setCanonicalForm(String canonicalForm){
        this.canonicalForm = canonicalForm;
    }
}
