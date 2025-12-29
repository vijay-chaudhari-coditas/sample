//package sample;
//
//import java.text.DecimalFormat;
//import java.text.DecimalFormatSymbols;
//import java.util.ArrayList;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//
//import com.github.javafaker.Faker;
//
//class AddOperation extends Thread {
//	int a, b;
//	private int result;
//	public AddOperation(int a, int b) {
//		this.a = a;
//		this.b = b;
//	}
//	public void run() {
//		result = a + b;
//	}
//	public int getResult() {
//		return result;
//	}
//}
//
//class SubstractionOperation extends Thread {
//	int a, b;
//	private int result;
//	public SubstractionOperation(int a, int b) {
//		this.a = a;
//		this.b = b;
//	}
//	public void run() {
//		result = a - b;
//	}
//	public int getResult() {
//		return result;
//	}
//}
//
//class DivisionOperation extends Thread {
//	int a, b;
//	private int result;
//	public DivisionOperation(int a, int b) {
//		this.a = a;
//		this.b = b;
//	}
//	public void run() {
//		result = a / b;
//	}
//	public int getResult() {
//		return result;
//	}
//}
//
//class MultiplicationOperation extends Thread {
//	int a, b;
//	private int result;
//	public MultiplicationOperation(int a, int b) {
//		this.a = a;
//		this.b = b;
//	}
//	public void run() {
//		result = a * b;
//	}
//	public int getResult() {
//		return result;
//	}
//}
//
//public class ArithmaticOperations {
//	public static void main(String[] args) {
////		int a = Integer.parseInt(args[0]);
////		int b = Integer.parseInt(args[1]);
////		
////		if(a <= 0 || b <= 0) {
////			System.out.println("Please enter positive number");
////			return;
////		}
////		
////		AddOperation addOperation = new AddOperation(a, b);
////		SubstractionOperation substractionOperation = new SubstractionOperation(a, b);
////		MultiplicationOperation multiplicationOperation = new MultiplicationOperation(a, b);
////		DivisionOperation divisionOperation = new DivisionOperation(a, b);
////		
////		Thread addThread = new Thread(addOperation);
////		Thread subThread = new Thread(substractionOperation);
////		Thread divThread = new Thread(divisionOperation);
////		Thread multiplyThread = new Thread(multiplicationOperation);
////		
////		addThread.start();
////		subThread.start();
////		divThread.start();
////		multiplyThread.start();
////		
////		System.out.println("Addition: " + addOperation.getResult());
////		System.out.println("Substraction: " + substractionOperation.getResult());
////		System.out.println("Division: " + divisionOperation.getResult());
////		System.out.println("Multiplication: " + multiplicationOperation.getResult());
//		
////		OrderItemDto item1 = new OrderItemDto("Vijay", "Chaudhari");
////		OrderItemDto item2 = new OrderItemDto("Vijay", "Chaudhari");
////		List<OrderItemDto> orders = new ArrayList<OrderItemDto>();
////		Set<OrderItemDto> ordersSet = new HashSet<OrderItemDto>();
////		orders.add(item1);
////		orders.add(item2);
////		ordersSet.add(item1);
////		ordersSet.add(item2);
////		Integer integer = 11;
////		String nameString = "Vijay";
////		System.out.println(ordersSet);
////		
////		System.out.println(nameString.hashCode());
//		
////		Faker faker = new Faker();
////		Long before = System.currentTimeMillis();
////		for(int i=0; i<1000; i++) {
////			OrderItemDto itemDto = new OrderItemDto(faker.name().firstName(), faker.name().lastName());
////			if(!orders.contains(itemDto)) {
////				orders.add(itemDto);
////			}
//////			ordersSet.add(itemDto);
////		}
////		Long after = System.currentTimeMillis();
////		
////		System.out.println(after - before);
////		System.out.println(orders.size());
//	
//		System.out.println(formatAmount(10000.342f));
//	}
//	
//	public static String formatAmount(float amount) {
//		String parts[] = Float.toString(amount).split("\\.");
//		StringBuilder result = new StringBuilder();
//		result.append(formatWithoutDecimal(parts[0]));
//		if(!parts[1].equals("0")) {
//			result.append("."+parts[1]);
//		}
//		return result.toString();
//	}
//	
//	public static String formatWithoutDecimal(String amount) {
//	    StringBuilder stringBuilder = new StringBuilder();
//	    char amountArray[] = amount.toCharArray();
//	    int a = 0, b = 0;
//	    for (int i = amountArray.length - 1; i >= 0; i--) {
//	        if (a < 3) {
//	            stringBuilder.append(amountArray[i]);
//	            a++;
//	        } else if (b < 2) {
//	            if (b == 0) {
//	                stringBuilder.append(",");
//	                stringBuilder.append(amountArray[i]);
//	                b++;
//	            } else {
//	                stringBuilder.append(amountArray[i]);
//	                b = 0;
//	            }
//	        }
//	    }
//	    return stringBuilder.reverse().toString();
//	}
//}
