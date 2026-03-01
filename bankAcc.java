class BankAccount{
String accountholder;
int balance;
BankAccount(int amount,String accountholder){
   this.accountholder=accountholder;
   // this.balance=balance;
}
 void deposit(int amount){
    if(amount>0){
      balance=balance+amount;
      System.out.println("Deposited : "+amount);
      System.out.println("Updated Balance: "+balance);
    }else{
      System.out.println("Invalid");
    }
 }
 void withdraw(int amount){
   if(amount > 0 && amount<=balance){
      balance=balance-amount;
      System.out.println("Withdraws: "+amount);
      System.out.println("updated balance: "+balance);
   }else{
      System.out.println("Invalid");
   }
 }
}
public class bankAcc {
public static void main(String[] args) {
   BankAccount b1=new BankAccount(100000,"priya");
   b1.deposit(30000);
   b1.withdraw(4000);
}
   
}