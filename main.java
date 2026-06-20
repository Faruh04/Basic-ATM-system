import java.util.Scanner;

public class Main {

    public static void main(String[] args){




    //balance
        float balance = 1000.00f;




            while(true){
        
                // Display the menu options
                System.out.println("Welcome to the ATM");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit\n");

                System.out.print("Please select an option: ");
                Scanner scanner = new Scanner(System.in); // Create a Scanner object to read user input

                int option = scanner.nextInt(); // Read the user's option


                Switch(option){
                    
                    //check balance
                    case 1:

                        System.out.println("Your current balance is: $" + balance);
                        
                        break;


                    //deposit
                    case 2:

                        System.out.println("Enter your deposit amount: ");
                        float depositAmount = scanner.nextFloat(); // Read the deposit amount
                        balance += depositAmount;
                        System.out.println("Deposit successful. Your new balance is: $" + balance);

                    //withdraw
                    case 3:

                        System.out.println("Enter the amount to withdraw: ");
                        float withdraw = scanner.nextFloat(); // Read the withdrawal amount
                            
                            if (withdraw > balance) {
                                
                                System.out.println("Insufficient funds. Your current balance is: $" + balance);
                            
                            } 
                            else {
                                
                                balance -= withdraw;
                                System.out.println("Withdrawal successful. Your new balance is: $" + balance);
                            
                            }
                    break;
 
                    //exit
                    case 4:

                        System.out.println("Thank you for using our ATM! \n Have a nice day!")

                        scanner.close;

                    break;
                }

            }
    }

}