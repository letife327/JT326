package org.example.part2;

public class Task {
    private String task_name;

    public String getTask_name() {
        return task_name;
    }

    public void setTask_name(String task_name) {
        this.task_name = task_name;
    }

    @Override
    public String toString() {
        return "Task{" +
                "task_name='" + task_name + '\'' +
                '}';
    }

    public Task(String task_name) {
        this.task_name = task_name;
    }
}
