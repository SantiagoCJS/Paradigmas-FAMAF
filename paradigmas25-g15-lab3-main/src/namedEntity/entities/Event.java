package namedEntity.entities;

import namedEntity.NamedEntity;
import java.time.LocalDate;

public class Event extends NamedEntity {
    private String canonicalForm;
    private LocalDate date;
    private boolean recurring;
    
    public Event(String name, String category, int frequency, String canonicalForm, LocalDate date, boolean recurring) {
        super(name, category, frequency);
        this.canonicalForm = canonicalForm;
        this.date = date;
        this.recurring = recurring;
    }
    public String getCanonicalForm(){
        return canonicalForm;
    }
    public void setCanonicalForm(String canonicalForm){
        this.canonicalForm = canonicalForm;
    }

    public LocalDate getDate(){
        return date;
    }
    public void setDate(LocalDate date){
        this.date = date;
    }

    public boolean isRecurring(){
        return recurring;
    }
    public void setRecurring(boolean recurring){
        this.recurring = recurring;
    }
}
