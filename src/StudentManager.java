import java.util.ArrayList;
public class StudentManager {
    private ArrayList<Student> students;
    public StudentManager() {
        students = new ArrayList<>();
    }
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }
    public void displayStudents(){
        if(students.isEmpty()){
            System.out.println("No Student Found");
            return;
        }
        for(Student student:students){
            System.out.println(students);
        }
    }
    public Student searchStudent(int id){
        for(Student student:students){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }
    public Student removeStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                students.remove(student);
                System.out.println("Student successfully removed");
                return student;
            }
        }
        System.out.println("Student not found");
        return null;
    }
    public void updateCourse(int id, String newCourse) {
        Student student = searchStudent(id);

        if (student != null) {
            student.setCourse(newCourse);
            System.out.println("Course updated successfully!");
        }
        else {
            System.out.println("Student not found.");
        }
    }


}
