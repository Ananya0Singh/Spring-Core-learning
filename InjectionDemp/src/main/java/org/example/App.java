package org.example;

public class App {
    public static void main(String[] args) {
        Student s = new Student(new JavaFullStack());//cunstroctor injection
       // Course course=new DSA();//dependency injection done
       // s.setCourse(course);//manual setter injection
        s.study();
    }
}
