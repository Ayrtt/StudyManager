public class Topic {
    private String name;

    public Topic(String name) {
        this.name = validateAndTrimString(name);
    }

    public String getName() {
        return name;
    }

    void setName(String name){
        this.name = validateAndTrimString(name);
    }

    private String validateAndTrimString(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        return str.trim();
    }

    @Override 
    public String toString() {
        return name;
    }
}