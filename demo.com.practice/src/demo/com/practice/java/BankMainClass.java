package demo.com.practice.java;

import java.util.ArrayList;

public class BankMainClass {

	public static  void main(String[] args) {

		BankAccountCreation obj1 = new BankAccountCreation(101, "Rajesh", "Hyderabad");
		BankAccountCreation obj2 = new BankAccountCreation(201, "Suresh", "Secunderabad");
		BankAccountCreation obj3 = new BankAccountCreation(301, "Dinesh", "Moinabad");
	//	BankAccountCreation obj4 = new BankAccountCreation(534, "Alley", "Kompally");

		ArrayList<BankAccountCreation> arrayList = new ArrayList<BankAccountCreation>();
		arrayList.add(obj1);
		arrayList.add(obj2);
		arrayList.add(obj3);
		
		
		
		
		
//		for(BankAccountCreation customer :arrayList) {
//			if(customer.custid > 200) {
//				
//				String string = customer.toString();
//				System.out.println(string);
//			}
//		}

	//	arrayList.stream().filter(e -> e.custid > 200).forEach(System.out::println);

	}
}
