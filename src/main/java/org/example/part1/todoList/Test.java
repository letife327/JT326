package org.example.part1.todoList;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {


        static ArrayList<User> users = new ArrayList<>();
        static User currentUser = null;

        static Scanner sc = new Scanner(System.in);

        static int userId = 1;
        static int taskId = 1;

        static UserService authService = new UserService();
        static TaskService taskService = new TaskService();

        public static void main(String[] args) {

            while (true) {

                if (currentUser == null) {
                    authMenu();
                } else {
                    taskMenu();
                }
            }
        }

        // ---------------- AUTH MENU ----------------
        static void authMenu() {

            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");

            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {

                case 1 -> {
                    System.out.print("Username: ");
                    String u = sc.nextLine();

                    System.out.print("Password: ");
                    String p = sc.nextLine();

                    currentUser = authService.register(users, userId++, u, p);
                }

                case 2 -> {
                    System.out.print("Username: ");
                    String u = sc.nextLine();

                    System.out.print("Password: ");
                    String p = sc.nextLine();

                    currentUser = authService.login(users, u, p);

                    if (currentUser == null)
                        System.out.println("Wrong credentials!");
                    else
                        System.out.println("Login success!");
                }

                case 0 -> System.exit(0);
            }
        }

        // ---------------- TASK MENU ----------------
        static void taskMenu() {

            System.out.println("\n--- TODO MENU ---");
            System.out.println("1. Add Task");
            System.out.println("2. Update Status");
            System.out.println("3. Delete Task");
            System.out.println("4. Show Tasks");
            System.out.println("5. Show Stats");
            System.out.println("0. Logout");

            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {

                case 1 -> {
                    System.out.print("Title: ");
                    String t = sc.nextLine();

                    System.out.print("Description: ");
                    String d = sc.nextLine();

                    System.out.print("Deadline: ");
                    String dl = sc.nextLine();

                    Task task = new Task(taskId++, t, d, dl);
                    taskService.addTask(currentUser, task);
                }

                case 2 -> {
                    System.out.print("Task ID: ");
                    int id = sc.nextInt();

                    System.out.println("1 TODO 2 IN_PROGRESS 3 DONE 4 CANCELLED");
                    int s = sc.nextInt();

                    Status status = switch (s) {
                        case 1 -> Status.TODO;
                        case 2 -> Status.IN_PROGRESS;
                        case 3 -> Status.DONE;
                        default -> Status.CANCELLED;
                    };

                    taskService.updateStatus(currentUser, id, status);
                }

                case 3 -> {
                    System.out.print("Task ID: ");
                    int id = sc.nextInt();
                    taskService.deleteTask(currentUser, id);
                }

                case 4 -> taskService.showTasks(currentUser);

                case 5 -> taskService.showStats(currentUser);

                case 0 -> currentUser = null;
            }
        }
}
