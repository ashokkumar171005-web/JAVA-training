import java.util.Scanner;
public class Findmax{
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int rows,cols;
    System.out.print("Enter the number of rows: ");
    rows= sc.nextInt();

    System.out.print("Enter the number of columns: ");
    cols= sc.nextInt();

    int[][] array1= new int[rows][cols];


    for(int i=0;i<rows;i++){
    for(int j=0;j<cols;j++){
        System.out.print("Enter the value: ");
        array1[i][j]=sc.nextInt();
    }
    }

    for(int i=0;i<rows;i++){
    for(int j=0;j<cols;j++){
        System.out.print("Enter the value: ");
        array1[i][j]=sc.nextInt();
    }
    }
    int max= 0;
    
    for(int i=0;i<rows;i++){
    for(int j=0;j<cols;j++){
        if (array1[i][j]>max){
            max=array1[i][j];
        }
        }
        }    
        System.out.println(max+ ": the maximum number ");
        sc.close();
}}