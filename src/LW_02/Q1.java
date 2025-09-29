package LW_02;

public class Q1 {
    public static void main(String[] args) {
        for (int row = 10; row <= 40; row += 10) {
            System.out.print(row + "\t");

            for (int col = 1; col <= 9; col++) {
                System.out.print((row + col) + "\t");
            }
            System.out.println();
        }
    }
}
