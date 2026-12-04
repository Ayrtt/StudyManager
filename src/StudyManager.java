import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class StudyManager {
    private List<Subject> subjects;

    public StudyManager() {
        this.subjects = new ArrayList<>();
    }

    public List<Subject> getAllSubjects() {
        return Collections.unmodifiableList(subjects);
    }

    public Subject getSubjectByName(String name) {
        String normalizedName = stringToLowerCase(validateAndTrimString(name));

        for (Subject subject : subjects) {
            if (stringToLowerCase(subject.getName()).equals(normalizedName)) {
                return subject;
            }
        }
        return null;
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

    public void addSubject(Subject subject) {
        if (subject == null) {
            throw new IllegalArgumentException("Subject to be added cannot be null.");
        }
        else if (getSubjectByName(subject.getName()) == null) {
            subjects.add(subject);
        }
    }

    public void removeSubject(String subjectName) {
        Subject subject = getSubjectByName(subjectName);
        if (subject != null) {
            subjects.remove(subject);
        }
    }

    public void renameSubject(String oldName, String newName) {
        Subject subject = getSubjectByName(oldName);
        Subject newSubject = getSubjectByName(newName);
        if (subject == null) {            
            throw new IllegalArgumentException("Subject with the old name does not exist.");
        }
        else if (newSubject != null && (subject != newSubject)) {
            throw new IllegalArgumentException("Subject with the new name already exists.");
        }
        else {
            subject.setName(newName);
        }
    }
}
