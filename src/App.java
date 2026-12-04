public class App {
    public static void main(String[] args) throws Exception {
        StudyManager studyManager = new StudyManager();
        Subject mathematics = new Subject("MaTheMatics  #");
        Subject physics = new Subject("Physics");

        studyManager.addSubject(mathematics);
        studyManager.addSubject(physics);

        try {
            studyManager.renameSubject("Mathematics", "Physics");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(studyManager.getAllSubjects());
    }
}
