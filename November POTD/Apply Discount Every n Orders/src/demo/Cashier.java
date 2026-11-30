package demo;

import java.util.HashMap;

public class Cashier {
	private int n;
	private int discount;
	private int customerCount;
	private HashMap<Integer, Integer> priceMap;

	public Cashier(int n, int discount, int[] products, int[] prices) {
		this.n = n;
		this.discount = discount;
		this.customerCount = 0;
		this.priceMap = new HashMap<>();
		for (int i = 0; i < products.length; i++) {
			priceMap.put(products[i], prices[i]);
		}
	}

	public double getBill(int[] product, int[] amount) {
		customerCount++;
		double payment = 0.0;
		for (int i = 0; i < product.length; i++) {
			payment += priceMap.get(product[i]) * amount[i];
		}
		if (customerCount % n == 0) {
			payment -= (payment * discount) / 100.0;
		}
		return payment;
	}
}