package feed;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import namedEntity.NamedEntity;
import namedEntity.heuristic.Heuristic;
import namedEntity.entities.*;

import java.io.Serializable;

/*Esta clase modela el contenido de un articulo (ie, un item en el caso del rss feed) */

public class Article implements Serializable {
    private String title;
    private String text;
    private Date publicationDate;
    private String link;
    
    private List<NamedEntity> namedEntityList = new ArrayList<NamedEntity>();
    
    
    public Article(String title, String text, Date publicationDate, String link) {
        super();
        this.title = title;
        this.text = text;
        this.publicationDate = publicationDate;
        this.link = link;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
    
    @Override
    public String toString() {
        return "Article [title=" + title + ", text=" + text + ", publicationDate=" + publicationDate + ", link=" + link
                + "]";
    }
    
    // Added getter for namedEntityList
    public List<NamedEntity> getNamedEntityList() {
        return namedEntityList;
    }
    
    public NamedEntity getNamedEntity(String namedEntity){
        for (NamedEntity n: namedEntityList){
            if (n.getName().compareTo(namedEntity) == 0){               
                return n;
            }
        }
        return null;
    }
    
    private NamedEntity createNamedEntity(String word, String category){

	    if ("Person".equals(category)){
        	return new Person(word, word, category, 1);
    	}
	    else if ("LastName".equals(category)){
        	return new LastName(word, word, category, 1, word, "");
   		}
    	else if ("Name".equals(category)){
        	return new Name(word, word, category, 1, word, "", new String[0]);
    	}
		else if ("Title".equals(category)){
        	return new Title(word, word, category, 1, word, "");
    	}
		else if ("Country".equals(category)){
        	return new Country(word, category, 1, 0, "");
    	}
		else if ("City".equals(category)){
        	return new City(word, category, 1, new Country("", "Country", 1, 0, ""), false, 0);
    	}
		else if ("Address".equals(category)){
        	return new Address(word, category, 1, new City("", "City", 1, new Country("", "Country", 1, 0, ""), false, 0));
    	}
		else if ("Location".equals(category)){
        	return new Location(word, category, 1);
    	}
		else if ("Organization".equals(category)){
        	return new Organization(word, category, 1, word, 0, "");
    	}
		else if ("Event".equals(category)){
        	return new Event(word, category, 1, word, java.time.LocalDate.now(), false);
    	}
    	else if ("Date".equals(category)){
        	return new DateEntity(word, category, 1, java.time.LocalDate.now(), word);
    	}
		else {
        	return new OtherEntity(word, category, 1, "");
    	}
	}
    public void computeNamedEntities(Heuristic h){
        String content = this.getTitle() + " " +  this.getText();  
            
        // Usamos una expresión regular para encontrar "palabras" que no contienen los caracteres a remover
        // Esto es para intentar mantener las palabras completas que la heurística pueda reconocer.

        Pattern pattern = Pattern.compile("\\b[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ]+\\b"); // Coincide con palabras (letras)
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            String word = matcher.group();

            if (h.isEntity(word)){
                NamedEntity ne = this.getNamedEntity(word);
                if (ne == null) {
                    String category = h.getCategory(word);
                    this.namedEntityList.add(createNamedEntity(word, category));
                }else {
                    ne.incFrequency();
                }
            }
        } 
    }

    
    public void prettyPrint() {
        System.out.println("**********************************************************************************************");
        System.out.println("Title: " + this.getTitle());
        System.out.println("Publication Date: " + this.getPublicationDate());
        System.out.println("Link: " + this.getLink());
        System.out.println("Text: " + this.getText());
        System.out.println("**********************************************************************************************");
        
    }
    
    public static void main(String[] args) {
          Article a = new Article("This Historically Black University Created Its Own Tech Intern Pipeline",
              "A new program at Bowie State connects computing students directly with companies, bypassing an often harsh Silicon Valley vetting process",
              new Date(),
              "https://www.nytimes.com/2023/04/05/technology/bowie-hbcu-tech-intern-pipeline.html"
              );
         
          a.prettyPrint();


          
          System.out.println("\nEntidades Nombradas encontradas:");
          for (NamedEntity entity : a.getNamedEntityList()) {
              entity.prettyPrint();
          }
    }
}