
import java.util.ArrayList;
import java.util.Arrays;

public class Lec13_ArrayList_Q {

    static int water_cintainer(ArrayList<Integer> List) {

        int Max_water = Integer.MIN_VALUE;

        // tc n2 
        // for (int i = 0; i < List.size(); i++) {
        //     for (int j = i + 1; j < List.size(); j++) {
        //         int height = Math.min(List.get(i), List.get(j));
        //         int width = j - i;
        //         int Water_Store = height * width;
        //         Max_water = Math.max(Max_water, Water_Store);
        //     }
        // }
        // tc n
        int left_pointer = 0;
        int right_pinter = List.size() - 1;

        while (left_pointer < right_pinter) {
            int height = Math.min(List.get(left_pointer), List.get(right_pinter));
            int width = right_pinter - left_pointer;
            int Water_Store = height * width;
            Max_water = Math.max(Max_water, Water_Store);

            if (List.get(left_pointer) < List.get(right_pinter)) {
                left_pointer++;
            } else {
                right_pinter--;
            }

        }
        return Max_water;

    }

    public static void main(String[] args) {

        ArrayList<Integer> List = new ArrayList<>(Arrays.asList(1, 8, 6, 2, 5, 4, 8, 3, 7));

        System.out.println(water_cintainer(List));

    }
}
