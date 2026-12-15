
public class transposearray {
    public static void main(String[] args){
        int[][] matrix ={
            {1, 2, 3},
            {4, 5,6}
        };
        int rows = matrix.length;
        int column = matrix[0].length;
        int[][] transpose = new int[column][rows];
        for(int i=0;i<rows;i++){
            for(int j=0;j<column;j++){
                transpose[j][i]=matrix[i][j];
            }
        }
        System.out.println("Transpose matix:");
        for(int i=0;i<column;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j]+ " ");
            }
            System.out.println();
        }
        
    }
}
