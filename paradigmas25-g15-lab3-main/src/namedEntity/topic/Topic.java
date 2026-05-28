package namedEntity.topic;

public class Topic {
    private String category;
    private String subcategory;

    public Topic(String category,String subcategory){
        this.category = category;
        this.subcategory = subcategory;
    }

    //getters y setters
    public String getCategory(){
        return category;
    }

    public String getSubcategory(){
        return subcategory;
    }

    public void setCategory(String a){
        this.category = a;

    }

    public void setSubcategory(String a){
        this.subcategory = a;
    }

    @Override
    public String toString() {
        return this.category;  
    }

}