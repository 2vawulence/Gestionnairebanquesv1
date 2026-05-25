public class BankAccount {
   public    String  account;
   public   double balance;

     public BankAccount(String account, double balance) {
          this.account = account;
          this.balance = balance;
     }

     public void afficherInfos() {
          System.out.println("Compte : " + account);
          System.out.println("Solde : " + balance);
     }


}
