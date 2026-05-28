package namedEntity;
import namedEntity.topic.Topic;
import java.io.Serializable;

/*Esta clase modela la nocion de entidad nombrada*/

public class NamedEntity implements Serializable{
	String name;
	String category; 
	int frequency;
	protected Topic topic;
	
	public NamedEntity(String name, String category, int frequency,Topic topic) {
		super();
		this.name = name;
		this.category = category;
		this.frequency = frequency;
		this.topic = topic;
	}

	public NamedEntity(String name, String category, int frequency) {
    this(name, category, frequency, null);
}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getFrequency() {
		return frequency;
	}

	public void setFrequency(int frequency) {
		this.frequency = frequency;
	}

	public void incFrequency() {
		this.frequency++;
	}

	//getter y setter de topic
	public void setTopic(Topic topic){
		this.topic = topic;
	}
	
	public Topic getTopic(){
		return topic;
	}

	@Override
	public String toString() {
		return "ObjectNamedEntity [name=" + name + ", frequency=" + frequency + ", topic = " + topic+ "]";
	}
	//public void prettyPrint(){
	//	System.out.println(this.getName() + " " + this.getFrequency());
	//}

	public void prettyPrint(){
    String topicInfo = (topic != null)
        ? topic.getCategory() + (topic.getSubcategory() != null ? " → " + topic.getSubcategory() : "")
        : "Sin topic";
    System.out.println(this.getName() + " [" + this.getCategory() + "] - Frecuencia: " + this.getFrequency() + " - Topic: " + topicInfo);
}

	
	
}