import java.time.LocalDate;

public class StudySession {
    private LocalDate date;
    private int durationInMinutes;
    private Subject subjects;
    private String notes;

    public StudySession(LocalDate date) {
        if (date == null) {
            this.date = getCurrentDate();
        } else {
            this.date = date;
        }
        this.durationInMinutes = 0;
        this.notes = "";
    }

    public LocalDate getDate() {
        return date;
    }

    private LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public Subject getSubjects() {
        return subjects;
    }

    public String getNotes() {
        return notes;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        } else {
            this.date = date;
        }
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public void setSubjects(Subject subjects) {
        this.subjects = subjects;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
