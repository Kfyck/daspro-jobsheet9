import java.util.Scanner;
public class assigment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;

        System.out.print("how many student? : ");
        int tstudent = sc.nextInt();

        int[] student = new int[tstudent];

        for(int i = 0; i < student.length; i++){
            System.out.print("Enter the score of student # " + (i +1) + ": ");
            student[i] = sc.nextInt();
            total += student[i];
        }
        double avarage = (double) total / student.length;
        
        int highest = student[0];
        int lowest = student[0];
        for(int i = 0; i < student.length; i++){
            if (student[i] > highest) {
                highest = student[i];
            }
            if (student[i] < lowest) {
                lowest = student[i];
            }
        }
        for(int i = 0; i < student.length; i++){
            String status = (student[i] > 70) ? "pass":"fail";
            System.out.println("Student # " + (i + 1) + ": " + student[i] + " (" + status + ")");
        }
        System.out.println("avarages: " + avarage);
        System.out.println("highest scor: " + highest);
        System.out.println("lowest score: " + lowest);
    }
}
