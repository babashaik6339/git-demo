package com.javatech.git_demo;

/**
 * Hello world!
 */
public class App {
	Order order;
	public void show(String data) {
		if (data == Constant.Data_Av) {
			System.out.println(data);
		}
	}

	public void addMethod() {
		System.out.println("new Method");
	}

	public void getOrder(){
		System.out.println(order.getOrderID()+" --- "+order.getName());
	}
	public static void main(String[] args) {
		System.out.println("Hello World!");
	}
}
