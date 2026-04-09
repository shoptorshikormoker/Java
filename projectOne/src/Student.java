public class Student {
    int id;
    String name;
    String program;
    int batch;
    String password;
    double CGPA;

    public Student(int id, String namme, String program, int batch, String password, double CGPA) {
        this.id = id;
        this.name = namme;
        this.program = program;
        this.batch = batch;
        this.password = password;
        this.CGPA = CGPA;
    }
    public String show() {
        return "id: " + id + ", Name: " + name + ", Program: " + program + ", Batch: " + batch + ", CGPA: " + CGPA;
    }

}
