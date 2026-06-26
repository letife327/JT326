package org.example.part5;

public class Task {
    public Long id;
    public String name;

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public Task(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
