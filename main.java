import java.util.Scanner;
public class main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.print("Account name: " );
		String name = sc.nextLine();
		
		System.out.print("Account number: ");
		String accountNumber = sc.nextLine();
		
		System.out.print("Transaction type (deposit/withdraw); ");
		String type = sc.nextLine();
		
		System.out.print("Current balance: ");
		double balanceBefore = sc.nextDouble();
		
		//TODO: calculate balanceAfter
		System.out.print("Transaction amount: ");
		double amount = sc.nextDouble();

		double balanceAfter = 0;
		
		
		
		
		if(type.equalsIgnoreCase("deposit")) {
			balanceAfter = balanceBefore + amount;
		}
			
			
		
		
		
		else if (type.equalsIgnoreCase("withdraw")) {
		
			if (amount > balanceBefore) {
				System.out.println("Insufficient funds");
				return;
				
				
			}
			
			balanceAfter = balanceBefore - amount;
			
			

			
				
				
				
			
			
				

		}
		else {

				System.out.println("Invalid transaction type. ");
				
			return;
		}
				
	
		
			
		
		

String maskedAccount = 
"****" + accountNumber.substring(accountNumber.length() - 4);	
		
		
		//TODO: mask account number 


		
		System.out.println("\n===== Bank Receipt =====");
		System.out.println("Account Holder: " + name);
		System.out.println("Account: " + maskedAccount);
		System.out.println("Transaction: " + type);
		System.out.printf("Amount: $%.2f%n", amount);
		System.out.printf("Balance Before: $%.2f%n", balanceBefore);
		System.out.printf("Balance After: $%.2f%n", balanceAfter);
		System.out.println("=========================");
		
		
		
		//TOD: print amount, balances
		System.out.println("================");


		
	}

}

