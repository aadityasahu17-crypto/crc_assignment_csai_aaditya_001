public class CallByValueReference {
    static void changeValue(int a) {
        a = 50;
    }

    static void changeArray(int[] arr) {
        arr[0] = 50;
    }

    public static void main(String[] args) {
        int a = 10;
        int[] arr = {10};

        changeValue(a);
        changeArray(arr);

        System.out.println(a);
        System.out.println(arr[0]);
    }
}
