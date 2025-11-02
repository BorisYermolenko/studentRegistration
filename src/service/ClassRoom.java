package service;

import model.Student;

import java.util.ArrayList;
import java.util.List;

public class ClassRoom {

    List<Student> students;

    public ClassRoom() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }

    public Student findStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equals(name)) {
                return student;
            }
        }
        return null;
    }

    public void printGrades() {
        for (Student student : students) {
            System.out.println(student.getName() + " (средняя оценка: " + student.getGrade() + ')');
        }
    }

}
