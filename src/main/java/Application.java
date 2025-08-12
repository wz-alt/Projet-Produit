import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IMetier<Produit> metier = new MetierProduitImpl();

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par ID");
            System.out.println("3. Ajouter un nouveau produit");
            System.out.println("4. Supprimer un produit par ID");
            System.out.println("5. Quitter");
            System.out.print("Choix : ");
            int choix = scanner.nextInt();
            scanner.nextLine(); // pour consommer le \n

            switch (choix) {
                case 1:
                    for (Produit p : metier.getAll()) {
                        System.out.println(p);
                    }
                    break;
                case 2:
                    System.out.print("Entrer l'ID du produit : ");
                    long idRecherche = scanner.nextLong();
                    Produit p = metier.findById(idRecherche);
                    if (p != null) {
                        System.out.println(p);
                    } else {
                        System.out.println("Produit introuvable.");
                    }
                    break;
                case 3:
                    System.out.print("ID : ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Nom : ");
                    String nom = scanner.nextLine();
                    System.out.print("Marque : ");
                    String marque = scanner.nextLine();
                    System.out.print("Prix : ");
                    double prix = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Description : ");
                    String desc = scanner.nextLine();
                    System.out.print("Stock : ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();
                    Produit nouveau = new Produit(id, nom, marque, prix, desc, stock);
                    metier.add(nouveau);
                    System.out.println("Produit ajouté.");
                    break;
                case 4:
                    System.out.print("Entrer l'ID du produit à supprimer : ");
                    long idSup = scanner.nextLong();
                    scanner.nextLine();
                    metier.delete(idSup);
                    System.out.println("Produit supprimé (si existant).");
                    break;
                case 5:
                    System.out.println("Fin du programme.");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }
}

