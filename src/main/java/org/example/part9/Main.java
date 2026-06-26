package org.example.part9;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Adile",22,"adile2003@gmail.com");
        StudentRepository studentRepository = new StudentRepository();
        //studentRepository.save(student);
       // System.out.println(studentRepository.findById(1));
        //findAll , update ,delete
        //studentRepository.update(2,student);
        studentRepository.deleteById(2);
        System.out.println(studentRepository.findAll());

    }
}
