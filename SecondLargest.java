
public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 25, 5, 40, 15};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        System.out.println(second == Integer.MIN_VALUE
                ? "No second largest" : second);
    }
}
