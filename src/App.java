public class App {
    public static void main(String[] args) throws Exception {
        Subject subject = new Subject("Mathematics");

        Topic java = new Topic("Java");
        Topic python = new Topic("Python");
        subject.addTopic(java);
        subject.addTopic(python);

        try {
            subject.renameTopic("Java", "Python");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        subject.renameTopic("Java", "JAVA");
        System.out.println(subject.getAllTopics());
        subject.renameTopic("Java", "C++");
        System.out.println(subject.getAllTopics());
    }
}
