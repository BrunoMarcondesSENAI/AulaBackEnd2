package aula2be;

import java.util.ArrayList;

public class Array1 {
	public static void main(String[] args) {

		ArrayList<Integer> numeros = new ArrayList<Integer>();

		numeros.add(1);
		numeros.add(2);
		numeros.add(3);
		int total = 0;

		for (int i = 0; i <= numeros.size(); i++) {
			total = total + numeros.get(i);
		}
		System.out.println(total);

	}
}