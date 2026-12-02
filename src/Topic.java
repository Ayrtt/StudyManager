public class Topic {
    private String name;

    public Topic(String name) {
        this.name = validateAndNormalizeString(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = validateAndNormalizeString(name);
    }

    private String validateAndNormalizeString(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or blank.");
        }
        return str.trim();
    }

    @Override 
    public String toString() {
        return name;
    }
}