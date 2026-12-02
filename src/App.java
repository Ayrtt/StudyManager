public class App {
    public static void main(String[] args) throws Exception {
        Subject subject = new Subject("Mathematics");

        subject.addTopic(new Topic("Java"));

        System.out.println(subject.getTopicByName("Java"));
        System.out.println(subject.getTopicByName("JAVA"));
        System.out.println(subject.getTopicByName(" java "));

        subject.addTopic(new Topic("JAVA"));
        subject.addTopic(new Topic("Python"));

        System.out.println(subject.getAllTopics());

        subject.removeTopic(" JAVA ");

        System.out.println(subject.getAllTopics());
        subject.getAllTopics().add(new Topic("C++"));
    }
}
