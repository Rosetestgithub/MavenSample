package practise;

import java.util.Scanner;

public class MatrixSum {
	int[][] arr1=new int[2][2];
	int[][] arr2=new int[2][2];
	int[][] sum=new int[2][2];
	Scanner sc=new Scanner(System.in);
	
	public void assignElement(int arr[][]) {
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				arr[i][j]=sc.nextInt();
			}
		}
	}
	
	public void displayMatrix(int arr[][]) {
		System.out.println();
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				System.out.print(arr[i][j] + "\t");
			}
			System.out.println();
		}
	}
	
	public void sumMatrix() {
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				sum[i][j]=arr1[i][j]+arr2[i][j];
			}
		}
	}
	
	
	public static void main(String[] args) {
	MatrixSum m=new MatrixSum();
	System.out.println("Enter 1st array");
	m.assignElement(m.arr1);
	System.out.println("Enter 2st array");
	m.assignElement(m.arr2);
	System.out.println("1st array");
	m.displayMatrix(m.arr1);
	System.out.println("2st array");
	m.displayMatrix(m.arr2);
	m.sumMatrix();
	System.out.println("Final Matrix");
	m.displayMatrix(m.sum);
	}

}
