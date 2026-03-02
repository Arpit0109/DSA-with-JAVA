
public class Lec8BitWise {

    public static void EvenOdd(int n) {

        if ((n & 1) == 1) {
            System.out.println("odd");
        } else {
            System.out.println("even");
        }

    }

    public static void getIthbit(int n, int i) {
        int j = 0;
        // while (j < i) {
        //     n /= 10;
        //     j++;
        // }

        // System.out.println(n);
        // if ((n & 1) == 1) {
        //     System.out.println(1);
        // } else {
        //     System.out.println(0);
        // }
        if ((n & (1 << i)) == 1) {
            System.out.println(1);

        } else {
            System.out.println(0);
        }

    }

    public static void setIthbit(int n, int i) {
        int newbit = n | (1 << i);

        System.out.println(newbit);
    }

    public static void clearIthbit(int n, int i) {
        int newbit = ~(1 << i);

        System.out.println(n & newbit);
    }

    public static void clearIbit(int n, int i) {
        int newbit = ((~0) << i);

        System.out.println(n & newbit);
    }

    public static void clearRange_of_bit(int n, int i, int j) {

        int a = (~0) << j + 1;
        // int b = (int) Math.pow(2, i)-1;
        int b = (1 << i) - 1;
        int newbit = a | b;

        System.out.println(n & newbit);
    }

    public static boolean isPowerOfTwo(int n) {
        return (n & (n - 1)) == 0;
    }

    public static void cntBitInSet(int n) {
        int cnt = 0;
        while (n > 0) {
            if ((n & 1) == 1) {
                cnt++;

            }
            n = (n >> 1);
        }
        System.out.println(cnt);
    }

    public static void swap(int a,int b)
    {

    }
    public static void main(String[] args) {

        int a = 101, b = 110;

        // System.out.println(a & b);
        // System.out.println(a | b);
        // System.out.println(~5);
        // System.out.println(5 << 2);
        // System.out.println(5 >> 2);
        // EvenOdd(111);
        // getIthbit(10, 3); // 1010 2 palce 0
        // setIthbit(10, 2); // 1010 becoe 1110 seth the nth bit intho 1
        // clearRange_of_bit(10, 2, 4);
        // System.out.println(isPowerOfTwo(4));
        cntBitInSet(15);

    }
}

//  & if both are 1 then only 1  
//  | if only 1 is 1 then 1
// ^ if boht are diff then 1  XOR
// ~ if its 0 then convert it to 1 
/*
  value stored in 8 bit so 5 stored as 00000101
  how ~ work
  first it create its nagation that is 11111101;
  now the msb that means most significient bit is 1 .last beat form left side
  now find out 1s and 2s compiment 
  1s = negation that means 00000101
  thn 2s = add 1  = 00000110  in binary 1+1 = 10
  that emans 2s = 6  but its made up form 1111101 this that is a negitve num cause its msd is 1
  that means the ~5 is -6

  note: ~ of any positve numb is Negetive
    011 010  101
             011   110
    010       

 */
//  << sheft num  digit to left  5<<2   101 10100 that means 20  and remenber
//   a<<b = a* 2^b  = 5<<2 = 5*2^2 = 20
// for right sift  a>>b = a/2^b

