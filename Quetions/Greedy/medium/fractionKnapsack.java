package Quetions.Greedy.medium;

import java.util.Arrays;

public class fractionKnapsack {
    // t.c -> nlog(n)+O(n)=>nlogn ,s.c-> O(1),
    // this is good when the value to weigth ratio is already sorted(decending), but
    // for the case when val = {120,100,60} and weight is = {30,20,10}, then we'll
    // have to get val/weight ratio and then perform this.
    public static double MaxValue(int[] val, int[] w) {
        double capacity = 50;
        double result = 0;

        for (int i = 0; i < val.length; i++) {
            if (w[i] <= capacity) {
                result += val[i];
                capacity -= w[i];
            } else {
                double fraction = capacity / w[i];
                double fractionalWight = val[i] * fraction;
                result += fractionalWight;
                capacity -= w[i];
            }
        }
        return result;
    }

    // t.c -> nlogn+n+n=> nlogn+2n=> n(logn+2)=> n(logn) , s.c-> O(n)
    public static double MaxValue1(int[] val, int[] w) {
        double capacity = 50;
        double result = 0;
        double[][] items = new double[val.length][3];
        for (int i = 0; i < val.length; i++) {
            items[i][0] = val[i];
            items[i][1] = w[i];
            items[i][2] = (double) val[i] / w[i];
        }
        Arrays.sort(items, (a, b) -> Double.compare(b[2], a[2]));
        for (int i = 0; i < items.length; i++) {
            if (items[i][1] <= capacity) {
                result += items[i][0];
                capacity -= items[i][1];
            } else {
                double fraction = (double) capacity / items[i][1];
                double fractionalPart = items[i][0] * fraction;
                result += fractionalPart;
                break;
            }
        }
        return result;

    }

    public static void main(String[] args) {
        int[] val = { 60, 100, 120 };
        int[] w = { 10, 20, 30 };
        System.out.println(fractionKnapsack.MaxValue1(val, w));
    }
}
