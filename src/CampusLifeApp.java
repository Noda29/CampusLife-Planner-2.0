import java.util.ArrayList;

public class CampusLifeApp {

    public static void main(String[] args) {

        System.out.println("University: Ala Too\n");

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("OOP Course Work", 2, 8));
        items.add(new Assignment("Discrete Math Homework", 4, 5));
        items.add(new ExamPreparation("English Midterm Prep", 3, 6));
        items.add(new ExamPreparation("OOP Final Exam Prep", 7, 10));
        items.add(new ClubEvent("Programming Club Meeting", 0, 2));

        System.out.println("All Plan Items:");
        for (PlanItem item : items) {
            if (item.isUrgent()) {
                System.out.println("URGENT -> " + item);
            } else {
                System.out.println(item);
            }
        }

        int totalRemaining = 0;
        PlanItem mostUrgent = null;

        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalRemaining += item.getEstimatedHours();
            }

            if (item.isUrgent() && mostUrgent == null) {
                mostUrgent = item;
            }
        }

        System.out.println("\nTotal remaining estimated hours: " + totalRemaining);

        if (mostUrgent != null) {
            System.out.println("Most urgent item: " + mostUrgent);
        }

        PlanItem updated = items.get(0);
        updated.markCompleted();

        System.out.println("\nAfter marking one item completed:");
        for (PlanItem item : items) {
            if (item.isUrgent()) {
                System.out.println("URGENT -> " + item);
            } else {
                System.out.println(item);
            }
        }

        totalRemaining = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalRemaining += item.getEstimatedHours();
            }
        }

        System.out.println("\nNew remaining estimated hours: " + totalRemaining);
    }
}
