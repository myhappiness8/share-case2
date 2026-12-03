package demo;

/**
 * Prints the 9x9 multiplication table in the classic triangular layout.
 */
public class MultiplicationTable {

    public static void main(String[] args) {
        for (int row = 1; row <= 9; row++) {
            StringBuilder line = new StringBuilder();
            for (int column = 1; column <= row; column++) {
                if (column > 1) {
                    line.append("  ");
                }
                line.append(String.format("%d*%d=%-2d", column, row, column * row));
            }
            System.out.println(line.toString().trim());
        }
    }
}
