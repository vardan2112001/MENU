package service;

import model.Student;

import java.util.Scanner;

public class StudentService {
    public Student create(){

        Scanner  scanner = new Scanner(System.in);
        System.out.println("Enter  Name:");
        String name = scanner.next();
        System.out.println("Enter Surname: ");
        String surname = scanner.next();
        System.out.println("Enter Year:");
        int year = scanner.nextInt();
        System.out.println("Enter Mark:");
        double mark = scanner.nextDouble();
        System.out.println("Enter Gender");
        char gender = scanner.next().charAt(0);
        System.out.println("PHD:");
        boolean PHD = scanner.hasNextBoolean();

        return new Student(name,surname,year,mark,gender,PHD);
    }

   /* public void youngestGirl(Student students[]){
        Student youngGirl = null;
        for(Student student : students) {
            if (student != null && student.getGender() == 'F') {
                if (youngGirl == null || student.getYear() > youngGirl.getYear()) {
                    youngGirl = student;
                }

            }
        }
        if(youngGirl!=null){
            youngGirl.printInfo();;

        }
        else{
            System.out.println("Only boys");
        }



            }*/
            /*public Student[] getPHDBoys(Student students[]){
          Student [] boys = new Student [students.length];
          int count = 0;

          for(Student student : students){

              if(student != null && student.getGender()=='F'){
                  continue;
              }
              if(student!= null && student.getGender()=='M'){
                  if(student.isPHD()==true){

                  boys[count]=student;
                  count++;
                  }
              }
          }

          return boys;

            }*/
            public void girlStudents(Student [] students){
        for(Student student : students){
            if(student != null && student.getGender()=='F'){
                student.printInfo();;
            }
        }
            }
            public void maxMark(Student s1, Student s2, Student s3){
              if(s1.getMark() > s2.getMark() && s1.getMark() > s3.getMark()){
                  s1.printInfo();
              }
              else if(s2.getMark() > s1.getMark() && s2.getMark() > s3.getMark()){
                  s2.printInfo();
              }
              else{
                  s3.printInfo();
              }
            }
             public void MaxYear(Student s1, Student s2){
                    if(s1.getYear() > s2.getYear()){
                        s1.printInfo();
                    }
                    else{
                        s2.printInfo();
                    }
             }
             public Student[] PHDBOYS(Student [] students){
             int count = 0;
            for(Student student:students){
                if(student !=null && student.getGender()=='M'){
                    if(student.isPHD()){
                        count++;
                    }
                }

            }
                 Student[] Boys = new Student[count];
            if(count == 0){
                return new Student[0];
            }
                 for(int i = 0, j = 0 ; i < students.length; i++){
                     if(students[i]!=null && students[i].getGender()=='M'){
                         if(students[i].isPHD()){
                             Boys[j] = students[i];
                             j++;
                         }
                     }

                 }
                 return Boys;
             }
             public void YoungGirl(Student[] students){
        Student youngGirl = null;
        for(Student student : students){
            if(student != null && student.getGender()=='F'){
                youngGirl = student;
            }
             if ( student!= null && student.getGender()=='F' && student.getYear() > youngGirl.getYear()){
                 youngGirl = student;
             }

        }
        if(youngGirl!=null){
            youngGirl.printInfo();
        }
        else{
            System.out.println("Only Boys");
        }
             }

            }










