/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: ArrayResizer.java
    Date: Feb 13, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class ArrayResizer {

    public static boolean isNonZeroRow(int[][] array2D, int r) {
        for (int i = 0; i < array2D[r].length; i++) {
            if (array2D[r][i] == 0) {
                return false;
            }
        }
        return true;
    }

    public static int numNonZeroRows(int[][] array2D) {
        int numRows = 0;
        for (int i = 0; i < array2D.length; i++) {
            if (isNonZeroRow(array2D, i)) {
                numRows++;
            }
        }
        return numRows;
    }

    public static int[][] resize(int[][] array2D) {
        int numNonZero = numNonZeroRows(array2D);
        int[][] result = new int[numNonZero][array2D[0].length];
        int zero = 0;
        for (int i = 0; i < array2D.length; i++) {
            if (isNonZeroRow(array2D, i)) {
                result[zero] = array2D[i];
                zero++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arr = {{2, 1, 0}, 
                       {1, 3, 2}, 
                       {0, 0, 0}, 
                       {4, 5, 6}};
        
        int [] [] newArr = resize(arr);
        for (int i = 0; i < newArr.length; i++) {
            for (int j = 0; j < newArr[0].length; j++) {
                System.out.print(newArr[i][j]);
            }
            System.out.println("");
        }
    }

}
