
public class Lec4buy_SellStock {

    public static void Buy_Sell(int arr[]) {
        int buy = arr[0];
        int sell = 0;
        int profilt = 0;
        int max_profilt = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            // if (arr[i] < buy) {
            //     buy = arr[i];
            // }
            buy = Math.min(arr[i], buy);

            profilt = arr[i] - buy;

            // if (profilt > max_profilt) {
            //     max_profilt = profilt;
            // }
            max_profilt = Math.max(profilt, max_profilt);
        }
        System.out.println(max_profilt);

    }

    public static void main(String[] args) {

        int arr[] = {7, 1, 5, 3, 6, 4};

        Buy_Sell(arr);
    }
}
