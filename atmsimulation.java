import java.util.*;
public class atmsimulation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int balance=1000;
        while (true) {
        System.out.println("welcome to the atm simulation");
        System.out.println("A. check balance");
        System.out.println("B. withdraw");
        System.out.println("C. deposit");       
        System.out.println("D. exit");
        String choice=sc.nextLine();
        switch(choice){
            case "A":
                System.out.println("Your balance : "+balance);
                break;
                case "B":
                System.out.println("Enter the amount to withdraw : ");
                int withdrawAmount=sc.nextInt();
                if(withdrawAmount>balance){ 
                    System.out.println("Insufficient balance");
                }
                else{
                    balance-=withdrawAmount;
                    System.out.println("You have withdrawn : "+withdrawAmount);
                    System.out.println("Your new balance : "+balance);
                }
                break;
                case "C":   
                System.out.println("Enter the amount to deposit : ");
                int depositAmount=sc.nextInt();
                balance+=depositAmount; 
                System.out.println("You have deposited : "+depositAmount);
                System.out.println("Your new balance : "+balance);
                break;
                case "D":
                System.out.println("Thank you for using the ATM simulation. Goodbye!");
                break;
                default:
                System.out.println("Invalid choice. Please try again.");           
             }     }
    }
}    