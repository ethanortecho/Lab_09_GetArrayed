import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();

        //task 1
        int[] dataPoints = new int[100];

        //task 2
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100);

        }

        //task 3
        for (int i = 0; i < dataPoints.length; i++) {
            if (i < dataPoints.length - 1) {
                System.out.print(dataPoints[i] + " | ");
            } else {
                System.out.print(dataPoints[i]);
            }
        }
        System.out.println();

        //task 4
        int sum = 0;
        int avg = 0;

        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        avg = sum / dataPoints.length;
        System.out.println("Average is " + avg);
        System.out.println("Sum is " + sum);

        //task 5
        Scanner sc = new Scanner(System.in);  // you must specify System.in
        int input = SafeInput.getRangedInt(sc, "Please input number", 1, 100);


        //task 6
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == input) {
                count++;
            }

        }
        System.out.println("Your number was found " + count + " times");


        //task 7
        boolean found = false;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == input) {

                System.out.println("The value " + input + " was found at array index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value " + input + " was not found :(");
        }

        //task 8
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }

        System.out.println("Minimum value in dataPoints: " + min);
        System.out.println("Maximum value in dataPoints: " + max);

        //task 9
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));

    }

    public static double getAverage(int values[]) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return (double) sum / values.length;
    }



}