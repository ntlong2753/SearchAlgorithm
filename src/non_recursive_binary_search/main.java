package non_recursive_binary_search;

import static non_recursive_binary_search.BinarySearch.binarySearch;
import static non_recursive_binary_search.BinarySearch.list;

public class main {
    public static void main(String[] args) {
        System.out.println(binarySearch(list, 2));
        System.out.println(binarySearch(list, 11));
        System.out.println(binarySearch(list, 79));
        System.out.println(binarySearch(list, 1));
        System.out.println(binarySearch(list, 5));
        System.out.println(binarySearch(list, 80));
    }
}
