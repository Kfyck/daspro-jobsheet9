import java.util.Scanner;
public class AverageScoreArray15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] studentScores = new int[10];
        int total = 0;
        double avarage;

        for(int i = 0; i < studentScores.length; i++){
            System.out.print("Enter the score for student # " + (i + 1) + ": ");
            studentScores[i] = input.nextInt();
            total += studentScores[i];
        }
        avarage = (double) total / studentScores.length;
        System.out.println("Total score: " + total);
        System.out.println("Avarage: " + avarage);

        String category;
        if (avarage >= 85) {
            category = "excellent";
        }
        else if (avarage >= 70) {
            category = "good";
        }
        else{
            category = "need improvment";
        }

        int highest = studentScores[0];
        int lowest = studentScores[0];
        for(int i = 0; i < studentScores.length; i++){
            if (studentScores[i] > highest) {
                highest = studentScores[i];
            }
            if (studentScores[i] < lowest) {
                lowest = studentScores[i];
            }
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println(category);
    }
}
