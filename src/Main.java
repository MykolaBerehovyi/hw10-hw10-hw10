public class Main {

    /* second part */
    public double power(double x, int n) {
        if (n == 0) {
            return 1;
        }
        return x * power(x, n - 1);
    }

    /* first part */
        public int sum1toN(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sum1toN(n - 1);
    }

    /* third part */

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int linearSearchRec(int[] arr, int target, int index) {
        if (index >= arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return linearSearchRec(arr, target, index + 1);
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static int binarySearchRec(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = (left + right) / 2;

        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            return binarySearchRec(arr, target, mid + 1, right);
        } else {
            return binarySearchRec(arr, target, left, mid - 1);
        }
    }

    public void main(String[] args) {
        System.out.println(sum1toN(10));
        System.out.println(power(10, 3));
        int[] arr = new int[100];
        for (int i = 0; i < 100; i++) {
            arr[i] = i * 2; // 0, 2, 4 (generating only even elements)
        }

        int targetExists = 40;
        int targetNotExists = 41;


        System.out.println(linearSearch(arr, targetExists));
        System.out.println(linearSearchRec(arr, targetExists, 0));
        System.out.println(binarySearch(arr, targetExists));
        System.out.println(binarySearchRec(arr, targetExists, 0, arr.length - 1));

        System.out.println(linearSearch(arr, targetNotExists));
        System.out.println(linearSearchRec(arr, targetNotExists, 0));
        System.out.println(binarySearch(arr, targetNotExists));
        System.out.println(binarySearchRec(arr, targetNotExists, 0, arr.length - 1));
    }
}