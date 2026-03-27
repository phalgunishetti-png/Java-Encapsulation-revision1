package Encapsulation;

import java.util.Scanner;
public class WalletSystemapp {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            WalletSystem w1 = new WalletSystem();
            System.out.println("Enter choice to make operations");
            System.out.println("===Menu===");
            System.out.println("1.CreateAccount");
            System.out.println("2.Check balance");
            System.out.println("3.Deposite Money");
            System.out.println("4.Withdraw Money");
            System.out.println("5.Change Password");
            System.out.println("6.Status of account");
            System.out.println("7.Transaction count");
            while(true) {
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        w1.createwallet();
                        System.out.println("Account created succefully");
                        break;
                    case 2:
                        if (w1.isAccountlocked()) {
                            System.out.println("Account is locked. No more attempts allowed:");
                            break;
                        }
                        System.out.println("Enter password to check balance");
                        String input = sc.next();
                        double result = w1.Checkbalance(input);
                        if (result != -1) {
                            System.out.println("Balance is: " + result);
                        } else {
                            System.out.println("Access denied");
                        }
                        break;
                    case 3:
                        System.out.println("Enter amount to deposite:");
                        double amount = sc.nextDouble();
                        System.out.println("Enter password");
                        String password1 = sc.next();
                        w1.Depositemoney(password1, amount);
                        double balance= w1.Checkbalance(password1);
                        System.out.println("Amount deposited sucessfully balance after deposition is "+balance);
                        break;
                    case 4:
                        System.out.println("Enter amount to withdraw:");
                        double withdrawamt = sc.nextDouble();
                        System.out.println("Enter password");
                        String password2 = sc.next();
                        w1.Withdrawmoney(password2, withdrawamt);
                        break;
                    case 5:
                        boolean status = w1.changepassword();
                        if (status) {
                            System.out.println("Password changed Succesfully:");
                        } else {
                            System.out.println("Password  not changed");
                        }
                        break;
                    case 6:
                        boolean Accountstatus = w1.isAccountlocked();
                        if (Accountstatus) {
                            System.out.println("Account Locked!");
                        } else {
                            System.out.println("Account is in active state");
                        }
                        break;
                    case 7:
                        System.out.println("Enter password to check transaction count:");
                        String pasw3=sc.next();
                        int tcount=w1.checktransactioncount(pasw3);
                        System.out.println(("Total "+ tcount +"transactons are carried"));
                        break;
                    default:
                        System.out.println("Entered Wrong Choice");
                }
            }
    }
}
