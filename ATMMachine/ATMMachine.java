package ATMMachine;
import java.util.Scanner;

class ATM{
    float Balance;
    int PIN = 5699;

    // Method for Check pin
    public void checkpin(){
        System.out.println("Enter your Pin : ");
        Scanner sc = new Scanner(System.in);
        int enteredpin = sc.nextInt();
        if(enteredpin == PIN){
            menu();
        }
        else{
            System.out.println("Enter a valid pin");
        }
    }

    // method for menu
    public void menu(){
        System.out.println("Enter your choice");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();

        if(option == 1){
            checkBalance();
        } else if (option == 2) {
            withdrawMoney();
        } else if (option == 3) {
            DepositMoney();
        } else if (option == 4) {
            return;
        } else{
            System.out.println("Enter a valid choice");
            menu();
        }

    }

    public void checkBalance(){
        System.out.println("Balance: "+ Balance);
        menu();
    }

    public void withdrawMoney(){
        System.out.println("Enter Amount to withdraw : ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        if(amount > Balance){
            System.out.println("Insufficient Balance");
        }
        else {
            Balance = Balance - amount;
            System.out.println("Money withdrawal successfully");
        }
        menu();
    }

    public void DepositMoney(){
        System.out.println("Enter the Amount : ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        Balance = Balance + amount;
        System.out.println("Money deposited successfully");
        menu();
    }

}

public class ATMMachine {
    public static void main(String[] args) {
        ATM obj = new ATM();
        obj.checkpin();

    }
}
