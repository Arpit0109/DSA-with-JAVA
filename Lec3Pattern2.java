
public class Lec3Pattern2 {

    public static void HollowRetangle(int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }

    public static void Inverted_half_piramid(int n) {

        // int temp = n;
        // for (int i = 1; i <= n; i++) {
        //     for (int j = 1; j <= n; j++) {
        //         if (j < temp) {
        //             System.out.print(" ");
        //         } else {
        //             System.out.print("*");
        //             if (j == n) {
        //                 temp--;
        //             }
        //         }
        //     }
        //     System.out.println();
        // }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {

                System.out.print(" ");

            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }

            System.out.println();

        }

    }

    public static void Inverted_half_piramid_Num(int n) {

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);

            }
            System.out.println();

        }
    }

    public static void Floyd(int n) {

        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(count + " ");
                count++;

            }
            System.out.println();

        }
    }

    public static void Zto1_Tringle(int n) {

        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                if (count == 1) {
                    System.out.print(count + " ");
                    count = 0;
                } else {
                    System.out.print(count + " ");
                    count = 1;
                }

            }
            System.out.println();

        }
    }

    public static void butterFly(int n) {
        for (int i = 1; i <= n; i++) {

            for (int k = 1; k <= i; k++) {
                System.out.print("*");

            }
            for (int k = i + 1; k <= 2 * n - i; k++) {
                System.out.print(" ");

            }
            for (int k = 2 * n - i + 1; k <= 2 * n; k++) {
                System.out.print("*");
            }

            System.out.println();

        }

        for (int i = n; i >= 1; i--) {

            for (int k = 1; k <= i; k++) {
                System.out.print("*");

            }
            for (int k = i + 1; k <= 2 * n - i; k++) {
                System.out.print(" ");

            }
            for (int k = 2 * n - i + 1; k <= 2 * n; k++) {
                System.out.print("*");
            }

            System.out.println();

        }

    }

    public static void romBus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = n + 1 - i; j <= 2 * n - i; j++) {
                System.out.print("*");

            }
            System.out.println();

        }
    }

    public static void hollw_romBus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();

        }
    }

    public static void diamond(int n) {

        for (int i = 1; i < n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");

            }

            System.out.println();

        }
        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");

            }

            System.out.println();

        }
    }

    public static void main(String[] args) {
        // HollowRetangle(6);
        // Inverted_half_piramid(6);
        // Inverted_half_piramid_Num(5);
        // Floyd(5);
        // Zto1_Tringle(5);
        // butterFly(5);
        // hollw_romBus(5);
        diamond(4);
    }
}
