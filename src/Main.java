public class Main {
    public static void main(String[] args) {
        System.out.println("Student Management System");
        Student student1 = new Student(101, "Prachi", 19, "CSE");
        System.out.println(student1);
        StudentManager manager = new StudentManager();
        manager.addStudent(student1);
    }
}
