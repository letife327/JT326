package org.example.part1.todoList;

public class TaskService {

    public void addTask(User user, Task task) {
        user.getTasks().add(task);
    }

    public void deleteTask(User user, int id) {
        user.getTasks().removeIf(t -> t.id == id);
    }

    public void updateStatus(User user, int id, Status status) {

        for (Task t : user.getTasks()) {
            if (t.id == id) {
                t.status = status;
                return;
            }
        }
    }

    public void showTasks(User user) {
        for (Task t : user.getTasks()) {
            System.out.println( t.toString());
        }
    }

    public void showStats(User user) {

        int todo = 0, in = 0, done = 0, cancel = 0;

        for (Task t : user.getTasks()) {
            switch (t.status) {
                case TODO -> todo++;
                case IN_PROGRESS -> in++;
                case DONE -> done++;
                case CANCELLED -> cancel++;
            }
        }

        System.out.println("TODO: " + todo);
        System.out.println("IN_PROGRESS: " + in);
        System.out.println("DONE: " + done);
        System.out.println("CANCELLED: " + cancel);
    }
}
