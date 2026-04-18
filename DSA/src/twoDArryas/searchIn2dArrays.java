package twoDArryas;


import java.util.Scanner;

public class searchIn2dArrays {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter Number of Colounms: ");
        int colums = sc.nextInt();

        int arr[][] = new int[rows][colums];

        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < colums ; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter Element which you are searching: ");
        int findNumber = sc.nextInt();

        for (int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < colums ; j++){
                if(findNumber == arr[i][j]){
                    System.out.print("index(" + i + "," + j +")");
                }
            }
        }
    }
}
