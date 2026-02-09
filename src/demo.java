public class demo {
    public static void main(String[] args) {
        System.out.println("---o(1)---");
        int[] arr = {6, 7, 4, 8, 10, 1, 5, 2, 3};
        System.out.println(arr[0]);
        System.out.println(" ");

        System.out.println("---o(n)---");
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += i;
        }
        System.out.println(sum);
        System.out.println(" ");

        System.out.println("---o(mn)---");
        String[] hobbies1 = {"game", "movie", "badminton"};
        String[] hobbies2 = {"badminton", "run", "game"};

        for (String string1 : hobbies1) {
            for (String string2 : hobbies2) {
                if (string1.equals(string2)) {
                    System.out.println("Shared interests: " + string1);
                }
            }
        }
        System.out.println(" ");

        System.out.println("---o(n^2)---");
        int[] arr1 = {6, 7, 4, 8, 10, 1, 5, 2, 3};
        for (int i = 0; i < arr1.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr1.length; j++) {
                if(arr1[j] < arr1[min]) {
                    min =j;
                }
            }
            int temp = arr1[i];
            arr1[i] = arr1[min];
            arr1[min] = temp;
        }
        for (int i : arr1) {
            System.out.print(i + " ");
        }
    }
}
