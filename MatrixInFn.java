// This program multiplies two matrices A and B, and stores the result in matrix d In Function.
// [[2,1,9], [6,2,4]] x [[5,0,5], [7,1,6], [6,3,7]]

import java.util.*;


public class MatrixInFn {

    public static int [][] matrixResult(int [][] A, int [][] B){
    int nRa, nRb, nCa, nCb;
    nCa = A[0].length;  // number of columns in A
    nCb = B[0].length;   // number of columns in B
    nRa = A.length;     // number of rows in A
    nRb = B.length;     // number of rows in B

    int [][] d = new int [nRa][nCb];

    if(nCa != nRb){
        System.out.println("Multiplication not possible");
    }
    
        for(int r=0; r<nRa; r++){
            for(int c=0; c<nCb; c++){

            int t =0 ;
                for(int k=0; k<3; k++){
                    int v = A[r][k] * B[k][c];
                    t = t + v;
                }
                d[r][c] = t;
        
    }
    }

    return d;
}
    public static void main(String[] args) {
    int [][] A = {{2,1,9}, {6,2,4}};
    int [][] B = {{5,0,5}, {7,1,6}, {6,3,7}};

          int [][] result = matrixResult(A, B);
            for(int i=0; i<2; i++){
                for(int j=0; j<3; j++){
                    System.out.print(result[i][j] + " ");
                }
            System.out.println();
            }
     }
}