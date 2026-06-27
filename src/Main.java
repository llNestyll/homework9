import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


/// 1
        int[] inputArray1 = {90, 100, 110, 120, 130};
        float[] outputArray1 = new float[4];
        int sum = 0;
        int maxSum = inputArray1[0];
        int minSum = inputArray1[0];
        System.out.println(Arrays.toString(inputArray1));
        for (int sumM : inputArray1) {
            sum += sumM;
            if (sumM > maxSum) {
                maxSum = sumM;
            }
            if (sumM < minSum) {
                minSum = sumM;
            }
        }
        double averageSum = (float) sum / inputArray1.length;
        outputArray1[0] = sum;
        outputArray1[1] = maxSum;
        outputArray1[2] = minSum;
        outputArray1[3] = (float) averageSum;
        System.out.println(Arrays.toString(outputArray1));


        System.out.println("");
        /// 2

        int[] inputArray2 = {73, 80, 64, 90, 55};
        float[] outputArray2 = new float[inputArray2.length];
        System.out.println(Arrays.toString(inputArray2));
        int index = 0;
        for (int salary : inputArray2) {
            outputArray2[index] = ((float) salary / 100) * 13;
            index++;
        }
        System.out.println(Arrays.toString(outputArray2));
        System.out.println("");
        /// 3
        int[] inputArray3 = {11530, 13900, 15550, 17000, 4800};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        int cher = 0;
        for (int bonus : inputArray3) {
            outputArray3[cher] = bonus > 5000;
            cher++;
        }

        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));
        System.out.println("");

        /// 4
        int[] inputArray4 = {90, 50, -12, 70, 65};
        boolean[] outputArray4 = {true};

        for (int remain : inputArray4) {
            if (remain < 0) {
                outputArray4[0] = false;
                break;
            }
        }

        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));

        /// 5
        System.out.println("");

        int[] inputArray5 = {90, 20, -35, 46, 80};
        int monthProfit = 0;

        for (int profit : inputArray5) {
            if (profit > 0) {
                monthProfit++;
            }
        }

        int[] outputArray5 = {monthProfit}; // создаём массив с одним элементом
        System.out.println("Количество прибыльных месяцев: " + Arrays.toString(outputArray5));
        System.out.println(Arrays.toString(inputArray5));
    }
}