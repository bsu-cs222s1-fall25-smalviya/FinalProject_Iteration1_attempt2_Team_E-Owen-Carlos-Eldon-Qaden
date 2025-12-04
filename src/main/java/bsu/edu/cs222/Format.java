package bsu.edu.cs222;

import java.util.ArrayList;

public class Format {
    public static void formatTaskList(ArrayList<String> taskName, ArrayList<String> taskDay) {

        int i;
        int j;

        String dayhold;
        String namehold;

        int compare1;
        int compare2;

        //replaces the days with numbers to more easily format the list in time order
        for( i = 0; i <= taskDay.size()-1; i++) {
            if (taskDay.get(i).equalsIgnoreCase("Monday")) {
                taskDay.set(i,"1");
            }
            else if (taskDay.get(i).equalsIgnoreCase("Tuesday")) {
                taskDay.set(i,"2");
            }
            else if (taskDay.get(i).equalsIgnoreCase("Wednesday")) {
                taskDay.set(i,"3");
            }
            else if (taskDay.get(i).equalsIgnoreCase("Thursday")) {
                taskDay.set(i,"4");
            }
            else if (taskDay.get(i).equalsIgnoreCase("Friday")) {
                taskDay.set(i,"5");
            }
            else if (taskDay.get(i).equalsIgnoreCase("Saturday")) {
                taskDay.set(i,"6");
            }
            else {
                taskDay.set(i,"7");
            }
        }
        System.out.println("Days convert INTS");

        //formats the array to be in order
        for (i = 0; i <= taskName.size()-1; i++) {
            compare1 = Integer.parseInt(taskDay.get(i));
            for (j = 0; j<= taskName.size()-1; j++) {
                compare2 = Integer.parseInt(taskDay.get(j));
                if (compare1 < compare2) {
                    dayhold = taskDay.get(i);
                    namehold = taskName.get(i);

                    taskDay.set(i,taskDay.get(j));
                    taskDay.set(j,dayhold);
                    taskName.set(i,taskName.get(j));
                    taskName.set(j,namehold);
                }
            }
        }

        //changes the numbers back to days for the print
        for( i = 0; i <= taskDay.size()-1; i++) {
            if (taskDay.get(i).equals("1")) {
                taskDay.set(i,"Monday");
            }
            else if (taskDay.get(i).equals("2")) {
                taskDay.set(i,"Tuesday");
            }
            else if (taskDay.get(i).equals("3")) {
                taskDay.set(i,"Wednesday");
            }
            else if (taskDay.get(i).equals("4")) {
                taskDay.set(i,"Thursday");
            }
            else if (taskDay.get(i).equals("5")) {
                taskDay.set(i,"Friday");
            }
            else if (taskDay.get(i).equals("6")) {
                taskDay.set(i,"Saturday");
            }
            else {
                taskDay.set(i,"Sunday");
            }

        }
    }
}
