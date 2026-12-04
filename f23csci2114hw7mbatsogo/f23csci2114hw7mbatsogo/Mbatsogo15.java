// 137846528820
public class Mbatsogo15 {
    public static void main(String[] args) {
        int size = 20;
        long[][] paths = new long[size + 1][size + 1];
        for (int index = 0; index <= size; index++) {
            paths[0][index] = 1;
            paths[index][0] = 1;
        }
        for (int row = 1; row <= size; row++) {
            for (int column = 1; column <= size; column++) {
                paths[row][column] = paths[row - 1][column] + paths[row][column - 1];
            }
        }
        System.out.println(paths[size][size]);
    }
}
