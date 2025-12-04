package bsu.edu.cs222;

import java.util.ArrayList;

public class Print {

    public static void printTaskList(ArrayList<String> taskName, ArrayList<String> taskDay){

        int i;

        for (i = 0; i <= taskName.size()-1; i++) {

            System.out.println("Task: " + taskName.get(i) + " Day: " + taskDay.get(i) + "\n");

        }

        System.out.println("-----Task List Printed-----");

        UserInputs.askToAdd();

    }
}
