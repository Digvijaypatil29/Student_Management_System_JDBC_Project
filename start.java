package default_package;

import student.manage.Student;
import student.manage.StudentDao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class start {
    public static void main(String[] args)throws IOException {
        System.out.println("Welcome to Student Management App");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            System.out.println("PRESS 1 to ADD student");
            System.out.println("PRESS 2 to DELETE student");
            System.out.println("PRESS 3 to display student");
            System.out.println("PRESS 4 to UPDATE details");
            System.out.println("PRESS 5 to exit app");
            int c = Integer.parseInt(br.readLine());

            if(c==1){
                //add student
                System.out.println("Enter user name :");
                String name=br.readLine();

                System.out.println("Enter user phone :");
                String phone = br.readLine();

                System.out.println("Enter user city : ");
                String city = br.readLine();

                Student st = new Student(name, phone, city);
                boolean ans = StudentDao.insertStudentToDB(st);
                if(ans){
                    System.out.println("Student is added successfully...");
                } else {
                    System.out.println("Something went wrong try again...");
                }
                System.out.println(st);

            } else if(c==2){
                //delete student
                System.out.println("Enter student id to delete: ");
                int userId = Integer.parseInt(br.readLine());

                boolean f = StudentDao.deleteStudent(userId);
                if(f){
                    System.out.println("Deleted");
                } else {
                    System.out.println("Something went wrong");
                }
            } else if(c==3){
                //display student
                StudentDao.showAllStudent();

            } else if(c == 4) {

                System.out.println("Enter Student ID:");
                int id = Integer.parseInt(br.readLine());

                System.out.println("Enter New Name:");
                String name = br.readLine();

                System.out.println("Enter New Phone:");
                String phone = br.readLine();

                System.out.println("Enter New City:");
                String city = br.readLine();

                Student st = new Student(id, name, phone, city);

                boolean ans = StudentDao.updateStudent(st);

                if(ans) {
                    System.out.println("Student Updated Successfully...");
                } else {
                    System.out.println("Update Failed...");
                }
            } else if(c==5){
                //exit app
                break;
            } else {

            }
        }
        System.out.println("Thankyou for using my application");
        System.out.println("See you soon...bye bye");
    }
}

