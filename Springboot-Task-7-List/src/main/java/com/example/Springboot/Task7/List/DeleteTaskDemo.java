package com.example.Springboot.Task7.List;

import java.util.ArrayList;

public class DeleteTaskDemo {

        public static void main(String[] args) {


            ArrayList<String> tasks = new ArrayList<>();

            tasks.add("Buy groceries");
            tasks.add("Call doctor");
            tasks.add("Finish report");

            System.out.println("Initial Task List");
            for (String task : tasks) {
                System.out.println("- " + task);
            }


            String targetTask = "Call doctor";


            boolean isDeleted = false;

            for (int i = 0; i < tasks.size(); i++) {

                if (tasks.get(i).equalsIgnoreCase(targetTask)) {

                    tasks.remove(i);
                    isDeleted = true;

                    System.out.println("Task" + targetTask + " deleted successfully.");
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Task not found. No deletion performed.");
            }


            System.out.println(" Final Task List ===");
            for (String task : tasks) {
                System.out.println("- " + task);
            }
        }
    }

