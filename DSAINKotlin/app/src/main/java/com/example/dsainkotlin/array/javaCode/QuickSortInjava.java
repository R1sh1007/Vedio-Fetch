package com.example.dsainkotlin.array.javaCode;


/**
 * Created by Rishi Porwal
 */
public class QuickSortInjava {

    public void quickS(int[] arr, int low, int high) {
        if (low < high) {
            int partitionIdx = partition(arr, low, high);
            quickS(arr, low, partitionIdx - 1);
            quickS(arr, partitionIdx + 1, high);
        }
    }

    public int partition(int[] arr, int l, int h) {
        int pivot = arr[h];
        int i = l - 1;

        for (int j = l; j < h; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, h);
        return i + 1;
    }

    public void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] array = {38, 27, 43, 3, 9, 82, 10};
        QuickSortInjava quickSort = new QuickSortInjava();
        quickSort.quickS(array, 0, array.length - 1);

        System.out.print("Sorted Array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
