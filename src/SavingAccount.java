public class SavingAccount extends BankAccount{
     double limit1;
    public SavingAccount(String account, double balance, double limit) {
        super(account, balance);
        this.limit1 = limit;
    }

    public void afficher() {
        afficherInfos();
        System.out.println("Limite : " + limit1);
    }
}
