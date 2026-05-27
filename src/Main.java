import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println();

        // Задача 1
        taskBorder(1, true);

        int[] intArr = new int[3];
        intArr[0] = 1;
        intArr[1] = 2;
        intArr[2] = 3;

        double[] doubleArr = {1.57, 7.654, 9.986};
        boolean[] boolArr = {true, true, false};

        // Задача 2
        taskBorder(2, false);

        for (int i = 0; i < intArr.length; i++) {
            System.out.print(intArr[i]);
            if (i < intArr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < doubleArr.length; i++) {
            System.out.print(doubleArr[i]);
            if (i < doubleArr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < boolArr.length; i++) {
            System.out.print(boolArr[i]);
            if (i < boolArr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Задача 3
        taskBorder(3, false);

        for (int i = intArr.length - 1; i >= 0; i--) {
            System.out.print(intArr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = doubleArr.length - 1; i >= 0; i--) {
            System.out.print(doubleArr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = boolArr.length - 1; i >= 0; i--) {
            System.out.print(boolArr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Задача 4
        taskBorder(4, false);

        for (int i = 0; i < intArr.length; i++) {
            if (intArr[i] % 2 != 0) {
                intArr[i] += 1;
            }
        }
        System.out.println(Arrays.toString(intArr));
    }

    public static void taskBorder(int taskNum, boolean isStart) {
        if (isStart == false) {
            System.out.println("-------------------------------");
        }

        System.out.println("ЗАДАЧА " + taskNum);
    }
}

