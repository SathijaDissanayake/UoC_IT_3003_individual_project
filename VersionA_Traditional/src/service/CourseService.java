package service;

import data.DataStore;
import model.Course;

import java.util.Scanner;

public class CourseService {

    Scanner sc = new Scanner(System.in);


    public void addCourse() {

        System.out.println("\n--- Add Course ---");


        System.out.print("Course ID : ");
        int id = sc.nextInt();
        sc.nextLine();


        System.out.print("Course Name : ");
        String name = sc.nextLine();


        System.out.print("Credits : ");
        int credits = sc.nextInt();


        Course course = new Course(
                id,
                name,
                credits
        );


        DataStore.courses.add(course);


        System.out.println("Course Added Successfully!");

    }



    public void viewCourses() {


        if(DataStore.courses.isEmpty()){

            System.out.println("No Courses Available.");
            return;

        }


        System.out.println("\n===== Courses =====");


        for(Course course : DataStore.courses){

            System.out.println("-----------------------");
            System.out.println(course);

        }

    }



    public Course findCourseById(int id){


        for(Course course : DataStore.courses){


            if(course.getCourseId()==id){

                return course;

            }

        }


        return null;

    }


}