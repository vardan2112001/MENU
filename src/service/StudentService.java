package service;

import model.Student;

import java.util.Scanner;

public class StudentService {
    public Student create(){
        Student student = new Student();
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
        student.setName(name);
        student.setSurname(surname);
        student.setYear(year);
        student.setMark(mark);
        student.setGender(gender);
        student.setPHD(PHD);
        return student;
    }

    public void youngestGirl(Student students[]){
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



            }
            public Student[] getPHDBoys(Student students[]){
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

            }
            public void girlStudents(Student [] students){
        for(Student student : students){
            if(student != null && student.getGender()=='F'){
                student.printInfo();;
            }
        }
            }
            public void getMark(Student s1,Student s2,Student s3){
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
             public void getMax(Student s1, Student s2){
                    if(s1.getYear() > s2.getYear()){
                        s1.printInfo();
                    }
                    else{
                        s2.printInfo();
                    }
             }



            }










