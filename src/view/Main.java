package view;
import control.OpController;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OpController op = new OpController();
		int n = sc.nextInt();
		while (n > 12 || n == 0) {
			n = sc.nextInt();
		}
		int res = op.fat(n);
		System.out.println(res);
	}

}
