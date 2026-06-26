package org.example.part2;

public class Test {

    public static void main(String[] args) {
        Task task = new Task("OOP_TASK");
        Person p1 = new Person(
                1,
                "Ali",
                task
        );


        Person p2 = new Person(
                p1.getId(),
                p1.getName(),
                p1.getTask()
        );
       p2.getTask().setTask_name("List_Task");

        System.out.println(p1);
        System.out.println(p2);

    }

}
