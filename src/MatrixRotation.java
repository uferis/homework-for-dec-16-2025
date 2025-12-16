import java.util.Arrays;

public class MatrixRotation {

    public static String matrixManipulation(int[][] matrix){

        int placeCoefficient = 0;
        int totalLength = matrix.length + matrix[0].length;



        String flattenedMatrix = "";
        int lastRowIndex = matrix.length - 1;



        for(int i = 0; i < matrix.length; i++) {
            if(i>0 && i<matrix.length-1) {
                flattenedMatrix += Integer.toString(matrix[i][lastRowIndex]);

            }
            for (int j = 0; j < matrix[i].length; j++) {
                flattenedMatrix += Integer.toString(matrix[i][j]);

            }
        }

        return flattenedMatrix;
    }

    public static void main(String[] args) {


    }
}
