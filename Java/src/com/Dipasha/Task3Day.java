package com.Dipasha;
//abstract class Appliance {
//	abstract void start();
//}
//
//class WashingMachine extends Appliance{
//	void start() {
//		System.out.println("Machine is good");
//	}
//
//}
//
//public class Task3Day {
//	public static void main(String[] args) {
//		Appliance a = new WashingMachine();
//		a.start();
//	}
//
//}
abstract class Payment {
	abstract void pay();
}

class UPIPayment extends Payment{
	void pay() {
		System.out.println(" Suitable payment successfully");
	}
}

public class Task3Day {
	public static void main(String[] args) {
		Payment p = new UPIPayment();
		p.pay();
	}

}

