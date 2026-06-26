package org.example.part5;

import java.util.List;

public class Test {
    public Student get(Student s) {
        return s;
    }

    public Teacher get(Teacher t) {
        return t;
    }

    public Task get(Task t) {
        return t;
    }

    public <T> T get(T anyOject){
        return anyOject;
    }

}
