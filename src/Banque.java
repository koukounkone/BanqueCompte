public class Banque {
    public static void main(String[] args) {

        // Création d’un compte courant
        CheckingAccount compteCourant = new CheckingAccount();

        compteCourant.account = "CHK001";
        compteCourant.balance = 250000;
        compteCourant.limit = 50000;

        // Création d’un compte épargne
        SavingsAccount compteEpargne = new SavingsAccount();

        compteEpargne.account = "SVG001";
        compteEpargne.balance = 500000;
        compteEpargne.interestRate = 5.5;

        // Création d’un certificat de dépôt
        COD certificat = new COD();

        certificat.account = "COD001";
        certificat.balance = 1000000;
        certificat.duration = 12;

        // Affichage des informations

        System.out.println("===== COMPTE COURANT =====");
        System.out.println("Compte : " + compteCourant.account);
        System.out.println("Solde : " + compteCourant.balance);
        System.out.println("Limite : " + compteCourant.limit);

        System.out.println();

        System.out.println("===== COMPTE EPARGNE =====");
        System.out.println("Compte : " + compteEpargne.account);
        System.out.println("Solde : " + compteEpargne.balance);
        System.out.println("Taux : " + compteEpargne.interestRate);

        System.out.println();

        System.out.println("===== CERTIFICAT DE DEPOT =====");
        System.out.println("Compte : " + certificat.account);
        System.out.println("Solde : " + certificat.balance);
        System.out.println("Durée : " + certificat.duration + " mois");
    }
}