
import java.util.Arrays;

public class Q2_knapSnak {

    static class Knapsnak {

        int weight;
        int value;
        double ratio;

        public Knapsnak(int weight, int value) {
            this.weight = weight;
            this.value = value;
            this.ratio = (double) value / weight;
        }

    }

    static void KnapsnakQ(Knapsnak objs[], int W) {
        Arrays.sort(objs, (a, b) -> {
            return Double.compare(b.ratio, a.ratio);
        });

        double maxProfit = 0;

        for (int i = 0; i < objs.length; i++) {

            if (W >= objs[i].weight) {
                W -= objs[i].weight;
                maxProfit += objs[i].value;
            } else {
                maxProfit += objs[i].ratio * W;
                W = 0;
                break;
            }

        }
        System.out.println(maxProfit);

    }

    public static void main(String[] args) {

        Knapsnak objs[] = {
            new Knapsnak(20, 100),
            new Knapsnak(10, 60),
            new Knapsnak(30, 120)};

        KnapsnakQ(objs, 50);

    }

}
