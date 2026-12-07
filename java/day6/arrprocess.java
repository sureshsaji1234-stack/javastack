import java.io.*;
import java.util.*;
//                                                            ---armstrong number---
public class arrprocess {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < 1000; i++) {
			int val = i;
			int a = 0;
			int total = 0;
			int count = 0;
			while (val > 0) {
				val /= 10;
				count++;
			}
			val = i;
			int []arr=new int[count];
			for(int j=0;j<count;j++) {
				a = (val % 10);
				arr[j]=a;
				val /= 10;
			}
			for(int j=0;j<count;j++) {
				total+=arr[j];
			}
			if (i == total) {
				System.out.print(i + " ");
			}
			total = 0;
		}

	}
}