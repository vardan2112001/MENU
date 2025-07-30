import model.Student;
import service.StudentService;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
       Student s1 =  service.create();
       s1.printInfo();



      //Student[] PBoys =  service.getPHDBoys(new Student[]{s1,s2,s3});
      /*for(Student student : PBoys){
          if(student!=null){
              student.printInfo();
          }
      }*/



        }
    }
