import model.Student;
import service.StudentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean isActive = true;
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();
        boolean notImplemented = true ;
        int count = 0;
        while(notImplemented){
            System.out.println("Enter the length of an array");
            int length = scanner.nextInt();
            count = length;
            notImplemented = false;
        }
        Student [] students = new Student[count];

        while(isActive){

            System.out.println("-------Menu-------");
            System.out.println("1.Create a student");
            System.out.println("2.Get student by maximum MARK");
            System.out.println("3.Get younger student by year ");
            System.out.println("4. Get female student");
            System.out.println("5.Get the youngest girl student");
            System.out.println("6.Get Male Aspirants");
            System.out.println("7.------Exit------");
            System.out.println("Enter a number");
            int number = scanner.nextInt();
            switch(number){
                case 1:

                    Student student = service.create();
                    for(int i = 0 ; i < students.length; i++){
                        if(students[i]==null){
                            students[i]=student;
                            break;
                        }
                    }
                    break;
                case 2 :
                    int countForMark=0;
                    for(int i = 0; i < students.length; i++){
                        if(students[i]!=null){
                            countForMark++;
                        }
                    }
                    if(countForMark < 3){
                        System.out.println("Not corresponding count for calling function");
                    }
                    else{
                        service.maxMark(students[0],students[1],students[2]);
                    }
                    break;
                case 3 :
                    int countForAge=0;
                    for(int i = 0 ; i < students.length; i++){
                        if(students[i]!=null){
                            countForAge++;
                        }
                    }
                    if(countForAge < 2){
                        System.out.println("Not corresponding members  for calling function");
                    }
                    else{
                        service.MaxYear(students[0],students[1]);
                    }

                    break;
                case 4 :
                    if(students[0]==null){
                        System.out.println("No corresponding members in array");
                    }
                    else{
                        service.girlStudents(students);
                    }
                    break;
                case 5:
                    service.YoungGirl(students);
                    break;
                case 6 :
                    int countForAspirants=0;
                    for(int i = 0 ; i < students.length; i++){
                        if(students[i]!=null){
                            countForAspirants++;
                        }
                    }
                    Student [] newStudents = new Student[countForAspirants];
                    for(int i = 0; i < students.length;i++){
                        if(students[i]!=null){
                        newStudents[i]=students[i];}
                    }
                    Student [] students1 = service.PHDBOYS(newStudents);
                    for(Student value : students1){
                        value.printInfo();
                        System.out.println("+++++++++++");
                    }
                    break;
                case 7:
                    isActive = false ;
                    break;
            }



        }




































       // StudentService service = new StudentService();
       //Student s1 =  service.create();
       // Student s2 =  service.create();
       // Student s3 =  service.create();
        //service.YG(new Student[]{s1,s2,s3});
        /*int [] arr = {4,9,6,-1,0,25};
        int count = 0 ;
        public int isSQRT(int [] arr){
            for (int i = 0; i < arr.length; i++) {
                int number = arr[i];
                if (number == 0 || number < 0) {
                    continue;
                }
                int j = 1;

                while (j * j <= number) {
                    if (j * j == number) {
                        count++;
                    }
                    j++;
                }


            }
            return;
        }
        int [] newArr = new int[count];
        for(int i = 0, j=0; i < arr.length; i++){
            newArr[j]=arr[i];
            j++;
            System.out.println(newArr[j]);
        }*/






      //Student[] PBoys =  service.getPHDBoys(new Student[]{s1,s2,s3});
      /*for(Student student : PBoys){
          if(student!=null){
              student.printInfo();
          }
      }*/



        }
    }
