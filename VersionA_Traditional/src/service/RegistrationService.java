package service;


import data.DataStore;
import model.Course;
import model.Registration;
import model.Student;

import java.util.Scanner;


public class RegistrationService {


    private StudentService studentService;
    private CourseService courseService;


    Scanner sc = new Scanner(System.in);



    public RegistrationService(
            StudentService studentService,
            CourseService courseService
    ){

        this.studentService = studentService;
        this.courseService = courseService;

    }




    public void registerCourse(){


        System.out.println("\n--- Register Student To Course ---");


        System.out.print("Enter Student ID : ");
        int studentId = sc.nextInt();



        Student student =
                studentService.findStudentById(studentId);



        if(student == null){

            System.out.println("Student Not Found!");
            return;

        }




        System.out.print("Enter Course ID : ");
        int courseId = sc.nextInt();



        Course course =
                courseService.findCourseById(courseId);



        if(course == null){

            System.out.println("Course Not Found!");
            return;

        }





        Registration registration =
                new Registration(student,course);



        DataStore.registrations.add(registration);



        System.out.println(
                "Student Registered To Course Successfully!"
        );


    }





    public void viewStudentCourses(){


        System.out.println("\n--- Student Courses ---");


        System.out.print("Enter Student ID : ");

        int studentId = sc.nextInt();



        boolean found = false;



        for(Registration registration :
                DataStore.registrations){



            if(registration.getStudent()
                    .getStudentId()==studentId){



                System.out.println("----------------------");


                System.out.println(
                        registration.getCourse()
                );


                found=true;


            }


        }



        if(!found){

            System.out.println(
                    "No Courses Found For Student."
            );

        }


    }





    public void dropCourse(){


        System.out.println("\n--- Drop Course ---");


        System.out.print("Enter Student ID : ");

        int studentId = sc.nextInt();



        System.out.print("Enter Course ID : ");

        int courseId = sc.nextInt();





        Registration removeRegistration = null;



        for(Registration registration :
                DataStore.registrations){



            if(
                    registration.getStudent()
                            .getStudentId()==studentId
                    &&
                    registration.getCourse()
                            .getCourseId()==courseId
            ){


                removeRegistration = registration;

                break;

            }


        }





        if(removeRegistration != null){


            DataStore.registrations
                    .remove(removeRegistration);



            System.out.println(
                    "Course Dropped Successfully!"
            );


        }
        else{


            System.out.println(
                    "Registration Not Found!"
            );


        }


    }



}