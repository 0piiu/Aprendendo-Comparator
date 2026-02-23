package application;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import entities.Product;

public class Program {
	public static void main(String[] args) {
		List<Product> list = new ArrayList<>();

		list.add(new Product("TV", 900.00));
		list.add(new Product("Tablet", 1000.00));
		list.add(new Product("Notebook", 1900.00));

	/*usando uma classe anonima para realizar a comparacao dos itens da minha lista, usando arrow function*/
		
	
		Comparator<Product> comp = (p1, p2) -> p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
		
		list.sort(comp);
		
		for(Product item: list) {
			System.out.println(item);
		}
		
		/* usando o metodo sort junto com uma interface a parte
		
		list.sort(new MyComparator()); /*
										 * instancio minha classe comparator para realizar a comparacao entre os itens
										 * de minha lista, dessa forma nao preciso usa o comparable direto na classe
										 * Product, ou entao usar o metodo collection.sort
										 */

	}
}
