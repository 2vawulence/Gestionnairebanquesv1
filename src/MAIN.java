public class MAIN {
    public static void main(String[] args) {

        CheckingAccount c1 = new CheckingAccount("SV001",500000,1000000);
        SavingAccount s1 = new SavingAccount("SVG456", 8000, 2.5);
        COD cod1 = new COD("COD789", 15000, 12);

        System.out.println("=== Checking Account ===");
        c1.afficher();

        System.out.println("\n=== Savings Account ===");
        s1.afficher();

        System.out.println("\n=== COD Account ===");
        cod1.afficher();
    }
}
