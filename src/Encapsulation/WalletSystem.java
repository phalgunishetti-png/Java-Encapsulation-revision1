package Encapsulation;

import java.util.Scanner;

import java.util.Scanner;

    public class WalletSystem {
        Scanner sc=new Scanner(System.in);
        private double balance;
        private String Password;
        private int  transactioncount=0;
        private int attempts=0;
        private  final  int Max_attempts=3;
        private  boolean isLocked=false;
        public void  createwallet(){
            System.out.println("Enter password to create account");
            String password=sc.next();
            System.out.println("Enter amount to create account");
            double balance=sc.nextDouble();
            this.balance=balance;
            this.Password=password;
        }
        public  void Depositemoney(String password,double amount ){
            if(Password.equals(password) && amount>0){
                balance+=amount;
                transactioncount=transactioncount+1;
            } else if (amount<=0) {
                System.out.println("Entered ivalid amount");
            } else{
                System.out.println("Password is incorrect");
            }
        }
        public double Checkbalance(String inputpasw){
            if(isLocked){
                System.out.println("your account is Locked");
                return -1;
            } else if (inputpasw.equals(Password)) {
                attempts=0;
                System.out.println("entered correct password");
                return  balance;
            }else{
                attempts=attempts+1;
                if(attempts>=Max_attempts){
                    isLocked=true;
                    System.out.println("Account is locked!");
                }
                return -1;
            }
        }
        public void Withdrawmoney(String inputpass,double amount){
            double  bwbalance=Checkbalance(inputpass);
            if(amount<bwbalance){
                balance-=amount;
                System.out.println("After withdrawing "+amount+" balance is "+balance);
                transactioncount+=1;
            }else{
                System.out.println("Entered amount is greater than balance");
            }
        }
        public  boolean  changepassword(){
            System.out.println("Enter old password for verification:");
            String pass=sc.next();
            if(pass.equals(Password)){
                System.out.println("Enter new password ");
                String newpassword=sc.next();
                this.Password=newpassword;
                return true;
            }
            return false;
        }
        public  boolean  isAccountlocked(){
            return isLocked;
        }
        public  int checktransactioncount(String psw) {
            if (psw.equals(Password)) {
                return transactioncount;
            }
            return 0;
        }

    }
