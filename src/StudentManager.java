import java.util.ArrayList;

public class StudentManager {
   private ArrayList<Student> students;
   public StudentManager(){
       students = new ArrayList<>();
   }
//add new students
public void addStudent(Student s){
       students.add(s);
    System.out.println("student added successfully");
}

   // display all students

    public void displayAllStudents(){
       if(students.isEmpty()){
           System.out.println("no student found");
       }
       else{
           for (Student s : students){
               System.out.println(s);
           }
       }
    }
    // find a student by id

    public Student findStudentById(int id)throws Exception{
       for(Student s : students){
           if(s.getId()==id){
               return s;
           }
       }
       throw new Exception("Student not found with ID : " + id);
    }

    public void updateStudent(int id, String name, int age, double grade)  throws Exception{
       Student s = findStudentById(id);
       s.setName(name);
       s.setAge(age);
       s.setGrade(grade);
        System.out.println("Student updated successfully!");
    }

    public void removeStudent(int id) throws Exception{
       Student s = findStudentById(id);
       students.remove(s);
        System.out.println("Student removed successfully!");
    }



}
