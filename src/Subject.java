import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Subject {
    private String name;
    private String color;
    private List<Topic> topics;

    public Subject(String name) {
        this.name = validateAndTrimString(name);
        this.topics = new ArrayList<>();
        this.color = validateColor(null);
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public List<Topic> getAllTopics() {
        return Collections.unmodifiableList(topics);
    }

    public Topic getTopicByName(String name) {
        String normalizedName = stringToLowerCase(validateAndTrimString(name));

        for (Topic topic : topics) {
            if (stringToLowerCase(topic.getName()).equals(normalizedName)) {
                return topic;
            }
        }
        return null;
    }

    void setName(String name) {
        this.name = validateAndTrimString(name);
    }
    
    public void setColor(String color) {
        this.color = validateColor(color);
    }

    private String validateColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            return "#bebbbb";
        } else if (color.matches("#[0-9A-Fa-f]{6}")) {
            return color;
        } else {
            throw new IllegalArgumentException("Invalid color format. Please provide a valid hex color code.");
        }
    }

    private String validateAndTrimString(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or blank.");
        }
        return str.trim();
    }

    private String stringToLowerCase(String str) {
        return str.toLowerCase(Locale.ROOT);
    }

    public void addTopic(Topic topic) {
        if (topic == null) {
            throw new IllegalArgumentException("Topic to be added cannot be null.");
        }
        else if (getTopicByName(topic.getName()) == null) {
            topics.add(topic);
        }
    }

    public void removeTopic(String topicName) {
        Topic topic = getTopicByName(topicName);
        if (topic != null) {
            topics.remove(topic);
        }
    }

    public void renameTopic(String oldName, String newName) {
        Topic topic = getTopicByName(oldName);
        Topic newTopic = getTopicByName(newName);
        if (topic == null) {            
            throw new IllegalArgumentException("Topic with the old name does not exist.");
        }
        else if (newTopic != null && (topic != newTopic)) {
            throw new IllegalArgumentException("Topic with the new name already exists.");
        }
        else {
            topic.setName(newName);
        }
    }

    @Override 
    public String toString() {
        return name;
    }
}