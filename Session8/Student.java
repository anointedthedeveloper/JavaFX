package Session8;

class Course {
    private String title;
    private long score;
    private int id;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public long getScore() { return score; }
    public void setScore(long score) { this.score = score; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}

public class Student {
    private Course course;

    public Student() {
        this.course = new Course();
        course.setScore(1000);
    }

    public long getScore() {
        return course.getScore();
    }

    public static void main(String[] args) {
        Student p = new Student();
        System.out.println(p.getScore());
    }
}
