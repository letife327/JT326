package org.example.part2;

public class Person {
    private int id;
    private String name;
    private Task task; //has a

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", task=" + task +
                '}';
    }

    public Person(int id, String name, Task task){
        this.id=id;
        this.name=name;
        this.task=new Task(task.getTask_name());
    }
    public Person(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }
}
