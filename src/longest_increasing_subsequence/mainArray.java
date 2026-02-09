package longest_increasing_subsequence;

import java.util.Scanner;

public class mainArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap chuoi: ");
        String str = sc.nextLine();
        char[] arrChar = str.toCharArray();

        for (int i = 0; i < arrChar.length - 1; i++) {
            for (int j = 0; j < arrChar.length - i - 1; j++) {
                if (arrChar[j] > arrChar[j + 1]) {
                    char temp = arrChar[j];
                    arrChar[j] = arrChar[j + 1];
                    arrChar[j + 1] = temp;
                }
            }
        }
        System.out.println(arrChar);
        for (int i = 0; i < arrChar.length; i++) {
            int min = i;
            for (int j = i + 1; j < arrChar.length; j++) {
                if(arrChar[j] < arrChar[min]) {
                    min = j;
                }
            }
            char temp = arrChar[i];
            arrChar[i] = arrChar[min];
            arrChar[min] = temp;
        }
        System.out.println(arrChar);
    }
}
