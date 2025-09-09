package org.karasev.tech;


import java.util.Arrays;

import static java.util.Arrays.stream;

public class Main {
    public static void main(String[] args) {
        int[] array = {1, 1, 1, 2, 2, 3, 3, 3, 3};
        int indexForWrite = 1;

        for (int i = 1; i < array.length; i++) {
            if (array[i] != array[i - 1]) {
                array[indexForWrite++] = array[i];
            }
        }

        int[] result = stream(array).limit(indexForWrite).toArray();
        System.out.print("Результат: " + Arrays.toString(result));
    }
}
