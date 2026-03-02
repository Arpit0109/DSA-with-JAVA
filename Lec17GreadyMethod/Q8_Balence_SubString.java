
public class Q8_Balence_SubString {

//   Maximum Balanced String Partitions
// We have balanced string str of size N with an equal number of L and R, the task is to find a
// maximum number X, such that a given string can be partitioned into X balanced substring. A
// string is called to be balanced if the number of ‘L’s in the string equals the number of ‘R’s.
    static void balanceStr(String str) {
        int x = 0;
        int cntL = 0;
        int cntR = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == 'L') {
                cntL++;
            } else {
                cntR++;
            }
            if (cntL == cntR) {
                x++;
            }

        }
        System.out.println(x);
    }

    public static void main(String[] args) {

        String str = "LRRRRLLRLLRL";
        balanceStr(str);
    }
}
