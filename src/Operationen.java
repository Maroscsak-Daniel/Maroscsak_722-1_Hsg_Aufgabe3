public class Operationen {

    public int[] zahl1;
    public int[] zahl2;

    public Operationen(int[] zahl1, int[] zahl2) {
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
    }


    public int[] summe() {
        int n = zahl1.length;
        int[] ergebnis = new int[n + 1];
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int s = zahl1[i] + zahl2[i] + carry;
            ergebnis[i + 1] = s % 10;
            carry = s / 10;
        }

        ergebnis[0] = carry;

        if (ergebnis[0] == 0) {
            int[] trimmed = new int[n];
            System.arraycopy(ergebnis, 1, trimmed, 0, n);
            return trimmed;
        }
        return ergebnis;
    }


    public int[] differenz() {
        int n = zahl1.length;
        int[] ergebnis = new int[n];
        int borrow = 0;

        for (int i = n - 1; i >= 0; i--) {
            int diff = zahl1[i] - zahl2[i] - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }
            ergebnis[i] = diff;
        }
        return ergebnis;
    }


    public int[] multiplikation() {
        int digit = zahl2[zahl2.length - 1];
        int n = zahl1.length;
        int[] ergebnis = new int[n + 1];
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int prod = zahl1[i] * digit + carry;
            ergebnis[i + 1] = prod % 10;
            carry = prod / 10;
        }
        ergebnis[0] = carry;

        if (ergebnis[0] == 0) {
            int[] trimmed = new int[n];
            System.arraycopy(ergebnis, 1, trimmed, 0, n);
            return trimmed;
        }
        return ergebnis;
    }


    public int[] division() {
        int divisor = zahl2[zahl2.length - 1];
        int n = zahl1.length;
        int[] ergebnis = new int[n];
        int rest = 0;

        for (int i = 0; i < n; i++) {
            int current = rest * 10 + zahl1[i];
            ergebnis[i] = current / divisor;
            rest = current % divisor;
        }
        return ergebnis;
    }

}
