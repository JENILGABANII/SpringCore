package org.example;

import org.example.Dao.StudentDao;
import org.example.entities.Student;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.List;

import static org.example.Dao.StudentDao.*;

public class App {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Config.xml");
        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);

        /*Student student = new Student(5656, "subhash kumar", "baroda");
        int i = studentDao.insertStudent(student);
        System.out.println("Done " + i);
        context.close(); // Good practice to close context*/

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        boolean go = true;
        while (go) {
            System.out.println("PRESS 1 for new student");
            System.out.println("PRESS 2 for display all students");
            System.out.println("PRESS 3 for get detail of single student");
            System.out.println("PRESS 4 for delete student");
            System.out.println("PRESS 5 for update student");
            System.out.println("PRESS 6 exit program");

            try {
                int i = Integer.parseInt(br.readLine());
                if (i == 1) {

                } else if (i == 2) {

                }
                switch (i) {
                    case 1:
                        System.out.println("Enter user id : ");
                        int id = Integer.parseInt(br.readLine());
                        System.out.println("Enter student name : ");
                        String name = br.readLine();
                        System.out.println("Enter user city : ");
                        String city = br.readLine();

                        Student student = new Student(id, name, city);
                        student.setId(id);
                        student.setName(name);
                        student.setCity(city);

                        int r = insert();
                        System.out.println(r + " inserted successfully");
                        break;
                    case 2:
                        List<Student> allStudents = StudentDao.getAllStudents();
                        for (Student s : allStudents) {
                            System.out.println(s.getId() + " " + s.getName() + " " + s.getCity());
                        }
                        break;
                    case 3:

                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        go = false;
                        break;
                }

            } catch (Exception e) {
                System.out.println("Invalid input please choose a valid number");
                System.out.println(e.getMessage());
            }
        }
    }
}