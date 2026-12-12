# jobsheet 9 

**Name:** Ilyasa Aghlazabarjad Saleksa  
**NIM:** 264107020234  
**Prodi:** Computer Science  
**Class:** TI-1I  

## Objective
1. Students are able to understand the concept of one-dimensional arrays and how to declare, initialize,
and access their elements in the Java programming language.
2. Students are able to write programs that use one-dimensional arrays to store and process data,
including the use of for and foreach loops.
3. Students are able to apply arithmetic operations to array elements, such as calculating the total,
average, highest value, and lowest value.
4. Students are able to apply simple searching and sorting algorithms to one-dimensional arrays.
5. Students are able to apply one-dimensional arrays to solve case studies that are relevant to campus
life and everyday situations.

## Experiment 1
```java
import java.util.Arrays;
public class NumberArray15 {
    public static void main(String[] args) {
        int[] numbers = new int[4];

        numbers[0] = 5;
        numbers[1] = 13;
        numbers[2] = -7;
        numbers[3] = 17;

        for(int i = 0; i< numbers.length; i++){
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
        for(int number : numbers){
            System.out.println(number);
        }
        System.out.println(Arrays.toString(numbers));
    }
}
```
### Question
1. If the elements of the numbers array are changed to 5.0, 12867, 7.5, 2000000, what happens? Why
does this happen?
2. Modify the program above by initializing the array elements at the same time the array is declared
(without new int[4] and without filling the elements one by one).
3. Change the display statement in step 4 to the following: System.out.println("numbers[" + i + "] = " +
numbers[i] + ", doubled = " + (numbers[i] * 2)); What is the output of the program? Explain the
meaning of the statement.
4. If the condition in the for loop above is changed to i <= 4, what is the output of the program? Why?
5. What is the difference between displaying an array using a for loop, a foreach loop, and
Arrays.toString() in step 5? When should each one be used?
### Answer
1. The program will produce a compilation error because the array is declared as an integer array (int[]), but 5.0 and 7.5 are decimal numbers (double),because Java does not automatically convert decimal values into integers because this could cause data loss.
2. 
```java
public class NumberArray15 {
    public static void main(String[] args) {

        int[] numbers = {5, 13, -7, 17};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
    }
}
```
3. 
```java
System.out.println("numbers[" + i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2));
```
output: 
numbers[0] = 5, doubled = 10,
numbers[1] = 13, doubled = 26,
numbers[2] = -7, doubled = -14,
numbers[3] = 17, doubled = 34,

- i represents the current array index.
- numbers[i] accesses the value stored at that index.
- numbers[i] * 2 multiplies the value by two. 
- System.out.println() displays the result.

4. The program will display the first four elements and then produce an ArrayIndexOutOfBoundsException. This happens because an array containing four elements has indexes from 0 to 3.
5. - For loop: Accesses elements using their indexes.	When indexes or modifications are needed.
   - Foreach: loop	Accesses each element directly without an index.	When displaying or reading elements.
   - Arrays: toString()	Displays the entire array in one line.	When quickly printing array contents.
## Experiment 2
```java
import java.util.Scanner;;
public class ScoreArray15 {
    public static void main(String[] args) {
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for(int i = 0; i < finalScores.length; i++){
            System.out.print("Enter the score for student # " + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }
        for(int i = 0; i < finalScores.length; i++){
            String status = (finalScores[i] > 70) ? "pass":"fail";
            System.out.println("Student # " + (i + 1) + ": " + finalScores[i] + " (" + status + ")");
        }
    }
}
```
### Question
1. What does the condition i < finalScores.length in the loop above mean?
2. Modify the program so that it displays only the scores of students who passed (score > 70), without
displaying those who failed. Explain the flow of the program!
3. Change the loops in steps 4 and 5 from for loops to foreach loops. Can all parts of the program be
converted to foreach? Explain which parts can and cannot be converted, along with the reasons.
4. Modify the program so that it also calculates and displays the number of students who passed and
the number of students who failed at the end of the program.
### Answer
1. The condition checks whether the current index i is smaller than the length of the finalScores array.
2. 
```java
for (int i = 0; i < finalScores.length; i++) {

    if (finalScores[i] > 70) {
        System.out.println("Student #" + (i + 1) +
            ": " + finalScores[i] + " (PASS)");
    }

}
```
Explanation:
1. The program checks each student's score using a loop.
2. The if statement checks whether the score is greater than 70.
3. If the condition is true, the student information is displayed.
4. If the condition is false, the program skips that student.
5. The loop continues until all scores have been checked.

3. Not all parts can be directly converted into foreach loops.
   - Step 4 – Entering scores:
  A foreach loop cannot directly assign values to array elements because it does not provide an array index. Therefore, a regular for loop is more suitable.
  - Step 5 – Displaying scores:
    A foreach loop can be used because it can directly access each score.
4. 
```java
int passed = 0;
int failed = 0;

for (int i = 0; i < finalScores.length; i++) {

    if (finalScores[i] > 70) {
        passed++;
    } else {
        failed++;
    }
}

System.out.println("Number of students passed: " + passed);
System.out.println("Number of students failed: " + failed);  
```
## Experiment 3
```java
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
```
### Question
1. Modify the code above so that it displays the number of students who passed, that is, students whose
score is greater than 70 (> 70).
2. Modify the program above so that it accepts the number of array elements from user input (not
always 10), while still calculating the total, average, highest value, and lowest value correctly.
3. Why is (double) total / studentScores.length used in the average calculation instead of simply total /
studentScores.length? Explain!
### Answer
1. 
```java
int passed = 0;

for (int i = 0; i < studentScores.length; i++) {

    if (studentScores[i] > 70) {
        passed++;
    }

}

System.out.println("Number of students passed: " + passed);
```
2. 
```java
import java.util.Scanner;

public class AverageScoreArray15 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }

        int[] studentScores = new int[n];

        int total = 0;

        for (int i = 0; i < studentScores.length; i++) {

            System.out.print("Enter score for student #" +
                (i + 1) + ": ");

            studentScores[i] = input.nextInt();

            total += studentScores[i];
        }

        double average = (double) total / studentScores.length;

        int highest = studentScores[0];
        int lowest = studentScores[0];

        for (int i = 1; i < studentScores.length; i++) {

            if (studentScores[i] > highest) {
                highest = studentScores[i];
            }

            if (studentScores[i] < lowest) {
                lowest = studentScores[i];
            }
        }

        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);

        input.close();
    }
}
```
3. The (double) conversion is used to perform floating-point division instead of integer division. Without (double), Java performs integer division when both operands are integers, which removes the decimal portion of the result.
## Experiment 4
part A
```java
public class ScoreSearch15 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        int key = 90;
        boolean found = false;

        for(int i = 0; i < scores.length; i++){
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Score " + key + " not found");
        }
    }
}
```
part B
```java
import java.util.Arrays;;
public class ScoreSort15 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        for(int i = 0; i < scores.length; i++){
            for(int j = 0; j < scores.length - 1 - i; j++){
                if (scores[j] > scores[j] +1) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```
### Question
1. Explain the meaning of the break; statement in the Part A code above!
2. Modify the Part A code so that the program accepts, as user input, the number of elements in the
scores array, the array contents, and a value (key) to search for, and then prints the index position of
that value (key) in the array.
3. Modify the Part A program so that it displays the message "The value you are looking for was not
found" in a more informative format when the value being searched for (key) does not exist in the
array.
4. Explain step by step how the bubble sort algorithm in Part B works, using the test data provided!
5. Modify the Part B program so that it sorts the array from the largest to the smallest value
(descending), instead of from the smallest to the largest
### Answer
1. The break; statement immediately terminates the loop when the searched value is found. It prevents the program from continuing to check unnecessary array elements after finding the target value.
2. 
```java
import java.util.Scanner;

public class ScoreSearch15 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size.");
            input.close();
            return;
        }

        int[] scores = new int[n];

        for (int i = 0; i < scores.length; i++) {

            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = input.nextInt();
        }

        System.out.print("Enter value to search: ");
        int key = input.nextInt();

        boolean found = false;

        for (int i = 0; i < scores.length; i++) {

            if (scores[i] == key) {

                System.out.println("Value " + key +
                    " found at index " + i);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Value " + key +
                " was not found in the array.");
        }

        input.close();
    }
}
```
3. 
```java
if (!found) {
    System.out.println("The value you are looking for (" +
        key + ") was not found in the array.");
}
```
4. Bubble sort compares adjacent elements and swaps them if the left element is greater than the right element. first 90 goes to the last position, then the 88, The remaining elements continue to be arranged in ascending order.
5. 
```java
import java.util.Arrays;

public class ScoreSort15 {

    public static void main(String[] args) {

        int[] scores = {78, 65, 90, 55, 88, 72};

        for (int i = 0; i < scores.length - 1; i++) {

            for (int j = 0; j < scores.length - 1 - i; j++) {

                if (scores[j] < scores[j + 1]) {

                    int temp = scores[j];

                    scores[j] = scores[j + 1];

                    scores[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(scores));
    }
}
```
## Assignment
### Assignment 1
```java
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
```
### Assignment 2
```java
import java.util.Scanner;
public class assigment2 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries", "Pulled Tea", "Cappuccino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};
        String[] pesanan;
        int total = 0;

        System.out.println("======== MENU ========");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf((i + 1) + ". %-17s Rp%6d\n", menu[i], harga[i]);
        }
        int fitur;
        do {
            System.out.println("=============================");
            System.out.println("1. search menu");
            System.out.println("2. order");
            System.out.println("3. exit");

            System.out.print("chose option(1/2/3): ");
            fitur = sc.nextInt();
            sc.nextLine();

            if (fitur == 1) {
                System.out.print("\nInput menu: ");
                String key = sc.nextLine();

                boolean ditemukan = false;

                for (int i = 0; i < menu.length; i++) {
                    if (menu[i].equalsIgnoreCase(key)) {
                        System.out.println("Menu " + menu[i] + " found, price: " + harga[i]);
                        ditemukan = true;
                        break;
                    }
                }
                if (!ditemukan) {
                    System.out.println("\nMenu not found.");
                }
            } else if (fitur == 2) {
                System.out.print("\nhow many order: ");
                int jumlahPesanan = sc.nextInt();
                sc.nextLine();

                if (jumlahPesanan <= 0) {
                    System.out.println("\nnumber of order invalid.");
                    continue;
                }
                pesanan = new String[jumlahPesanan];

                for (int i = 0; i < pesanan.length; i++) {
                    boolean ditemukan = false;
                    do {
                        System.out.print("order no " + (i + 1) + ": ");
                        pesanan[i] = sc.nextLine();
                        for (String item : menu) {
                            if (pesanan[i].equalsIgnoreCase(item)) {
                                ditemukan = true;
                            }
                        }
                        if (!ditemukan) {
                            System.out.println("menu not found.");
                        }
                    } while (!ditemukan);
                }

                System.out.println("\n\n---------your order--------\n");
                for (int i = 0; i < pesanan.length; i++) {
                    for (int j = 0; j < menu.length; j++) {
                        if (pesanan[i].equalsIgnoreCase(menu[j])) {
                            System.out.printf((i + 1) + ". %-17s Rp%6d\n", menu[j], harga[j]);
                            total += harga[j];
                        }
                    }
                }
                System.out.println("\nTotal: Rp " + total + " --------------\n\n");
                break;
            } else if (fitur != 3) {
                System.out.println("\ninvalid choice!");
            }
        } while (fitur != 3);

    }
}
```
}
```
