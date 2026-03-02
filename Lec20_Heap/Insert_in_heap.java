
import java.util.ArrayList;
import java.util.Arrays;

public class Insert_in_heap {

    static class Heap {

        ArrayList<Integer> al = new ArrayList<>();

        void add(int data) {
            al.add(data);

            int x = al.size() - 1;

            int par = (x - 1) / 2;

            while (x > 0 && al.get(x) < al.get(par)) {
                int temp = al.get(x);
                al.set(x, al.get(par));
                al.set(par, temp);

                x = par;
                par = (x - 1) / 2;
            }
        }

        int peak() {
            return al.get(0);
        }

        void heapify(int i) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            int minidx = i;

            if (left < al.size() && al.get(minidx) > al.get(left)) {
                minidx = left;
            }
            if (right < al.size() && al.get(minidx) > al.get(right)) {
                minidx = right;
            }

            if (minidx != i) {
                int temp = al.get(minidx);
                al.set(minidx, al.get(i));
                al.set(i, temp);

                heapify(minidx);

            }

        }

        boolean isEmpty() {
            return al.size() == 0;
        }

        int remove() {

            int data = al.get(0);
            int temp = al.get(0);
            al.set(0, al.get(al.size() - 1));
            al.set(al.size() - 1, temp);

            al.remove(al.size() - 1);

            heapify(0);

            return data;

        }

        void maxHeap(int[] arr, int i, int size) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int max = i;

            if (left < size && arr[left] > arr[max]) {
                max = left;
            }
            if (right < size && arr[right] > arr[max]) {
                max = right;
            }

            if (max != i) {
                int temp = arr[max];

                arr[max] = arr[i];
                arr[i] = temp;

                maxHeap(arr, max, size);
            }

        }

        void heapSort(int[] arr) {

            for (int i = arr.length / 2; i >= 0; i--) {
                maxHeap(arr, i, arr.length);

            }

            for (int i = arr.length - 1; i >= 0; i--) {
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;
                maxHeap(arr, 0, i);
            }

        }

    }

    public static void main(String[] args) {
        Heap h = new Heap();

        // h.add(3);
        // h.add(4);
        // h.add(1);
        // h.add(5);
        // while (!h.isEmpty()) {
        //     System.out.print(h.peak() + " ");
        //     h.remove();
        // }
        int arr[] = {1, 2, 4, 5, 3};

        h.heapSort(arr);

        System.out.println(Arrays.toString(arr));

    }
}
