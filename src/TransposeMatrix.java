import java.util.Arrays;

public class TransposeMatrix {

    public static void transpose(int[][] matrix){

        int[][] transposedMatrix = new int[3][3];
        int offsetCoefficient = 0;

        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++) {
                transposedMatrix[j][i] = matrix[i ][j- offsetCoefficient];
                //System.out.println(Arrays.toString(transposedMatrix));
                //offsetCoefficient = 0;

            }
            offsetCoefficient ++;
            System.out.println(Arrays.toString(transposedMatrix[i]));

        }


    }

    public static void main(String[] args) {

        transpose(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
        });

    }
}
