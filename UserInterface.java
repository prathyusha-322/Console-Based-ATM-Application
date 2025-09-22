package packg2;
import java.util.Scanner;
public class UserInterf {
      private double bal ;
      
      UserInterf(double intialbal){
    	  this.bal = intialbal;
      }
      public void withdraw(double amt) {
    	  if(amt>0 && amt<=bal) {
    		  bal-=amt;
    		  System.out.println(amt);
    	  }else {
    		  System.out.println("insuffient"+amt);
    	  }
      }
      public void deposite(double amt) {
    	  if(amt>0) {
    	  bal+=amt;
    	  System.out.println(amt);
      }else {
    	  System.out.println("invalid deposite amt");
      }
      }
      public void checkbal() {
    	  System.out.println("balance :"+bal);
      }
      
     public static void main(String[] args) {
    	 Scanner s = new Scanner(System.in);
    	 UserInterf obj = new UserInterf(10000);
    	 int choice = 0;
    	 
    	 while(choice!=4) {
    		 System.out.println("\n===== ATM Menu =====");
             System.out.println("1. Check Balance");
             System.out.println("2. Deposit");
             System.out.println("3. Withdraw");
             System.out.println("4. Exit");
             System.out.print(" Enter your choice: ");
             choice = s.nextInt();
             switch (choice) {
             case 1:
                 obj.checkbal();
                 break;
             case 2:
                 System.out.print("Enter deposit amount: ");
                 double dep = s.nextDouble();
                 obj.deposite(dep);
                 break;
             case 3:
                 System.out.print("Enter withdrawal amount: ");
                 double wd = s.nextDouble();
                 obj.withdraw(wd);
                 break;
             case 4:
                 System.out.println("Thank you for using ATM!");
                 break;
             default:
                 System.out.println(" Invalid choice. Try again.");
    	 }
     }
}
}
