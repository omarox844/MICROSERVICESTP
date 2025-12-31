package ma.projet;

import java.time.LocalDate;
import java.util.List;
import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;

public class App {
    public static void main(String[] args) {
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeService ligneCommandeService = new LigneCommandeService();

        Categorie catLaptop = new Categorie("CAT-LAPTOP", "Ordinateurs portables");
        Categorie catScreen = new Categorie("CAT-SCREEN", "Ecrans");
        categorieService.create(catLaptop);
        categorieService.create(catScreen);

        Produit es12 = new Produit("ES12", 120.0, catLaptop);
        Produit zr5 = new Produit("ZR5", 100.0, catLaptop);
        Produit e8s = new Produit("E8S", 200.0, catScreen);
        produitService.create(es12);
        produitService.create(zr5);
        produitService.create(e8s);

        Commande commande = new Commande(LocalDate.of(2013, 3, 14));
        commandeService.create(commande);

        LigneCommandeProduit l1 = new LigneCommandeProduit(es12, commande, 7);
        LigneCommandeProduit l2 = new LigneCommandeProduit(zr5, commande, 14);
        LigneCommandeProduit l3 = new LigneCommandeProduit(e8s, commande, 5);

        commande.getLignes().add(l1);
        commande.getLignes().add(l2);
        commande.getLignes().add(l3);

        es12.getLignes().add(l1);
        zr5.getLignes().add(l2);
        e8s.getLignes().add(l3);

        ligneCommandeService.create(l1);
        ligneCommandeService.create(l2);
        ligneCommandeService.create(l3);

        printCommandeDetail(commande.getId(), commande.getDate());
        printProduits(produitService.findOrderedInCommande(commande.getId()));

        System.out.println();
        System.out.println("Produits par categorie 'Ordinateurs portables':");
        printProduits(produitService.findByCategorie(catLaptop));

        System.out.println();
        System.out.println("Produits commandes entre le 01/03/2013 et le 31/03/2013:");
        printProduits(produitService.findOrderedBetween(
                LocalDate.of(2013, 3, 1),
                LocalDate.of(2013, 3, 31)));

        System.out.println();
        System.out.println("Produits avec un prix > 100 DH:");
        printProduits(produitService.findWithPriceGreaterThan(100.0));

        HibernateUtil.shutdown();
    }

    private static void printCommandeDetail(Integer id, LocalDate date) {
        System.out.println("Commande : " + id + "  Date : " + date);
        System.out.println("Liste des produits :");
        System.out.printf("%10s %6s %10s%n", "Reference", "Prix", "Quantite");
    }

    private static void printProduits(List<Produit> produits) {
        for (Produit p : produits) {
            int qty = p.getLignes() == null ? 0
                    : p.getLignes().stream().mapToInt(LigneCommandeProduit::getQuantite).sum();
            System.out.printf("%10s %6.0f %10d%n", p.getReference(), p.getPrix(), qty);
        }
    }
}
