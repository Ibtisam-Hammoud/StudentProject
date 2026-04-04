package Studentwork;

import java.util.Scanner;
// ادخال العلامات
public class StudentInput {
	public static int[] inputMarks() {
	    Scanner input = new Scanner(System.in);
	    int[] marks = new int[5];

	    for (int i = 0; i < marks.length; i++) {
	        marks[i] = input.nextInt();
	    }

	    return marks;
	}
	//  الطالب 2 مجموع العلامات
	public static int sum(int[] arr) {
	    int sum = 0;
	    for (int i = 0; i < arr.length; i++) {
	        sum += arr[i];
	    }
	    return sum;
	}
	//الطالب 3: إيجاد أكبر علامة
	public static int max(int[] arr) {
	    int max = arr[0];

	    for (int i = 1; i < arr.length; i++) {
	        if (arr[i] > max) {
	            max = arr[i];
	        }
	    }
	    return max;
	}
	public static void display(int[] arr, int sum, int max) {
	    System.out.println("Marks:");
	    for (int i = 0; i < arr.length; i++) {
	        System.out.println(arr[i]);
	    }
	    System.out.println("Sum = " + sum);
	    System.out.println("Max = " + max);
	}
	public static void main(String[] args) {
	    int[] marks = inputMarks();
	    int total = sum(marks);
	    int maxValue = max(marks);
	    display(marks, total, maxValue);
	    
	}


}
