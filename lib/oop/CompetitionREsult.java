package lib.oop;

import java.util.*;

public class CompetitionREsult {
    private int contestantID;
    private double[] judgesScore;
    private double averageScore;

    // Constructor
    public CompetitionREsult(int contestantID) {
        this.contestantID = contestantID;
        this.judgesScore = new double[5];
        Scanner sc = new Scanner(System.in);
        double total = 0;

        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print("Enter score from judge " + (i + 1) + " (0-10): ");
                double score = sc.nextDouble();
                if (score >= 0 && score <= 10) {
                    judgesScore[i] = score;
                    total += score;
                    break;
                } else {
                    System.out.println("Invalid score! Please enter between 0 and 10.");
                }
            }
        }
        averageScore = total / 5;
    }

    public double getAverageScore() {
        return averageScore;

    }

    public int getContestantID() {
        return contestantID;
    }

    public void display() {
        System.out.printf("Contestant ID: %d | Average Score: %.2f\n", contestantID, averageScore);
    }

    public static void sortArray(CompetitionREsult[] comp_array, int total_data) {
        for (int i = 0; i < total_data - 1; i++) {
            for (int j = 0; j < total_data - i - 1; j++) {
                if (comp_array[j].getAverageScore() < comp_array[j + 1].getAverageScore()) {
                    CompetitionREsult temp = comp_array[j];
                    comp_array[j] = comp_array[j + 1];
                    comp_array[j + 1] = temp;
                }
            }
        }
    }

    public static CompetitionREsult[] shortlisted(CompetitionREsult[] comp_array, int total_data, int required) {
        sortArray(comp_array, total_data);
        CompetitionREsult[] top = new CompetitionREsult[required];
        for (int i = 0; i < required; i++) {
            top[i] = comp_array[i];
        }
        return top;
    }

    public static int indexOf(CompetitionREsult[] comp_array, int total_data, int contestantID) {
        for (int i = 0; i < total_data; i++) {
            if (comp_array[i].getContestantID() == contestantID) {
                return i;
            }
        }
        return -1;
    }

    // Main method with menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CompetitionREsult[] results = new CompetitionREsult[100];
        int totalData = 0;

        while (true) {
            System.out.println("\n----- Graphic Designing Competition Menu -----");
            System.out.println("1. Submit Result");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Shortlist Contestants");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    if (totalData >= 100) {
                        System.out.println("Maximum contestants limit reached.");
                        break;
                    }
                    System.out.print("Enter contestant ID: ");
                    int id = sc.nextInt();
                    if (indexOf(results, totalData, id) != -1) {
                        System.out.println("Contestant ID already exists!");
                        break;
                    }
                    results[totalData] = new CompetitionREsult(id);
                    totalData++;
                    System.out.println("Result submitted successfully.");
                    break;
                case 2:
                    if (totalData == 0) {
                        System.out.println("No results to display.");
                        break;
                    }
                    sortArray(results, totalData);
                    System.out.println("\n--- Leaderboard ---");
                    for (int i = 0; i < totalData; i++) {
                        results[i].display();
                    }
                    break;

                case 3:
                    if (totalData == 0) {
                        System.out.println("No contestants available to shortlist.");
                        break;
                    }
                    System.out.print("Enter number of contestants to shortlist: ");
                    int required = sc.nextInt();
                    if (required <= 0 || required > totalData) {
                        System.out.println("Invalid number!");
                        break;
                    }
                    CompetitionREsult[] top = shortlisted(results, totalData, required);
                    System.out.println("\n--- Shortlisted Contestants ---");
                    for (CompetitionREsult cr : top) {
                        cr.display();
                    }
                    break;

                case 4:
                    System.out.println("Exiting program. Thank you!");
                    return;

                default:
                    System.out.println("Invalid option. Please choose 1–4.");
            }
        }
    }
}
