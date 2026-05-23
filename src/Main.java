public class Main {

    public static void main(String[] args) {

        // Créer une instance de chaque classe enfant
        CheckingAccount compte1 = new CheckingAccount("CHAC-1", 150000.00, 500.0);
        SavingsAccount  compte2 = new SavingsAccount("SAAC-1", 30000.0);
        COD             compte3 = new COD("COD-1", 10000.0);

        // Lire les attributs hérités
        System.out.println("Compte Courant ");
        System.out.println("Numéro  : " + compte1.account);
        System.out.println("Solde   : " + compte1.balance);
        System.out.println("Limite  : " + compte1.limit);

        System.out.println("\n Compte Épargne");
        System.out.println("Numéro  : " + compte2.account);
        System.out.println("Solde   : " + compte2.balance);

        System.out.println("\n Certificat de Dépôt ");
        System.out.println("Numéro  : " + compte3.account);
        System.out.println("Solde   : " + compte3.balance);

        // Modifier un attribut directement
        compte1.balance = 2000.0;
        System.out.println("\nNouveau solde compte courant : " + compte1.balance);
    }
}