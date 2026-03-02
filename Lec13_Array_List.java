
import java.util.ArrayList;

public class Lec13_Array_List {

    public static void main(String[] args) {

        // ArrayList<Integer> List = new ArrayList<>();
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();

        ArrayList<Integer> List1 = new ArrayList<>();
        List1.add(1);
        List1.add(2);
        mainList.add(List1);

        ArrayList<Integer> List2 = new ArrayList<>();
        List2.add(3);
        List2.add(4);
        mainList.add(List2);

        System.out.println(mainList);

        for (int i = 0; i < mainList.size(); i++) {
            ArrayList<Integer> currList = mainList.get(i);

            for (int j = 0; j < currList.size(); j++) {

                System.out.print(currList.get(j) + " ");

            }
            System.out.println();

        }

        // List.add(2);
        // List.add(11);
        // List.add(6);
        // List.add(9);
        // List.add(8);
        // int max = Integer.MIN_VALUE;
        // for (int i = 0; i < List.size(); i++) { 
        //     max = Math.max(max, List.get(i));
        // }
        // System.out.println(max);
        // int temp = List.get(1);
        // List.set(1, List.get(2));
        // List.set(2, temp);
        // System.out.println(List);
    }
}
