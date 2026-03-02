
import java.util.Arrays;

public class Q4_Max_lengthChainPair {

    static class Pair {

        int a;
        int b;

        public Pair(int a, int b) {
            this.a = a;
            this.b = b;
        }

    }

    static void Max_L_Pair(Pair pairs[]) {
        int ans = 1;

        Arrays.sort(pairs, (a, b) -> {
            return a.b - b.b;
        });

        int LastTime = pairs[0].b;

        for (int i = 1; i < pairs.length; i++) {
            if (LastTime < pairs[i].a) {
                ans += 1;
                LastTime = pairs[i].b;
            }
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {

        Pair Pairs[] = {
            new Pair(5, 24),
            new Pair(39, 60),
            new Pair(5, 28),
            new Pair(27, 40),
            new Pair(50, 90),};

        Max_L_Pair(Pairs);
    }
}
