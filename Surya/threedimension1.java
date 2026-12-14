import java.util.Scanner;
public class threedimension1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row:");
        int row = sc.nextInt();

        System.out.print("Enter column:");
        int column = sc.nextInt();

        System.out.print("Enter block:");
        int block = sc.nextInt();

        int[][][] arr = new int[row][column][block];
        System.out.println("Enter array elements:");
        for(int i = 0;i < row;i++){
            for(int j = 0;j < column;j++){
                for(int k = 0;k < block;k++){
                    arr[i][j][k] = sc.nextInt();
                } 
            }
            System.out.println("3D array:");
            for(int i = 0;i < row;i++){
                for(int j = 0;j < column;j++){
                    for(int k = 0;k < block;k++){
                        System.out.print(arr[i][j][k] + " ");

                    }
                    System.out.println();

                }
                sc.close();
            }
        }





    }
}