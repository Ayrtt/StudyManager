import java.util.ArrayList;
import java.util.List;

public class Subject {
    private String name;
    private String color;
    private List<Topic> topics;

    public Subject(String name) {
        this.name = name;
        this.topics = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public List<Topic> getTopics() {
        return topics;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void setColor(String color) {
        this.color = color;
    }

    private boolean isTopicAlreadyAdded(Topic topic) {
        return getTopics().stream()
        .anyMatch(t -> t.getName()
        .equals(topic.getName()));
    }

    public void addTopic(Topic topic) {
        if (!isTopicAlreadyAdded(topic)) {
            topics.add(topic);
        }
        else{
            System.out.println("Topic already exists in the subject.");
        }
    }

    public void removeTopic(Topic topic) {
        if (isTopicAlreadyAdded(topic)) {
            topics.remove(topic);
        }
        else{
            System.out.println("Topic does not exist in the subject.");
        }
    }
}