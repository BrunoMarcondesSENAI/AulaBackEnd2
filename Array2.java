package aula2be;

import java.util.ArrayList;

public class Array2 {
	public static void main(String[] args) {
		ArrayList<Integer> numeros = new ArrayList<Integer>();

		numeros.add(1);
		numeros.add(2);
		numeros.add(3);
		numeros.add(4);
		numeros.add(5);
		numeros.add(6);

		for (int i = 0; i < numeros.size(); i++) {
			if (numeros.get(i) % 2 == 0) {
				System.out.println(numeros.get(i));
			}
		}
	}
}