import java.util.Arrays;

public static void main(String[] args) {
    int[] z1 = {1, 3, 0, 0, 0, 0, 0, 0, 0};
    int[] z2 = {8, 7, 0, 0, 0, 0, 0, 0, 0};
    Operationen op1 = new Operationen(z1, z2);

    System.out.println("Summe: " + Arrays.toString(op1.summe()));

    int[] a = {8, 3, 0, 0, 0, 0, 0, 0, 0};
    int[] b = {5, 4, 0, 0, 0, 0, 0, 0, 0};
    Operationen op2 = new Operationen(a, b);
    System.out.println("Differenz: "+ Arrays.toString(op2.differenz()));

    int[] m1 = {2, 3, 6, 0, 0, 0, 0, 0, 0};
    int[] m2 = {2}; // nur eine Ziffer
    Operationen op3 = new Operationen(m1, m2);
    System.out.println("Multiplikation: " + Arrays.toString(op3.multiplikation()));

    int[] d1 = {2, 3, 6, 0, 0, 0, 0, 0, 0};
    int[] d2 = {2};
    Operationen op4 = new Operationen(d1, d2);
    System.out.println("Division: " + Arrays.toString(op4.division()));
}