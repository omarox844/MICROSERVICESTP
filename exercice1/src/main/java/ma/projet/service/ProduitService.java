package ma.projet.service;

import java.time.LocalDate;
import java.util.List;
import ma.projet.classes.Categorie;
import ma.projet.classes.Produit;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

public class ProduitService extends AbstractService<Produit> {
    public ProduitService() {
        super(HibernateUtil.getSessionFactory(), Produit.class);
    }

    public List<Produit> findByCategorie(Categorie categorie) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "select distinct p from Produit p " +
                                    "left join fetch p.lignes l " +
                                    "where p.categorie = :categorie",
                            Produit.class)
                    .setParameter("categorie", categorie)
                    .list();
        }
    }

    public List<Produit> findOrderedBetween(LocalDate start, LocalDate end) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "select distinct p from Produit p " +
                            "left join fetch p.lignes l " +
                            "join l.commande c " +
                                    "where c.date between :start and :end",
                            Produit.class)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .list();
        }
    }

    public List<Produit> findOrderedInCommande(int commandeId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "select distinct p from Produit p " +
                            "left join fetch p.lignes l " +
                                    "where l.commande.id = :commandeId",
                            Produit.class)
                    .setParameter("commandeId", commandeId)
                    .list();
        }
    }

    public List<Produit> findWithPriceGreaterThan(double minPrice) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                        "select distinct p from Produit p " +
                            "left join fetch p.lignes l " +
                            "where p.prix > :minPrice",
                            Produit.class)
                    .setParameter("minPrice", minPrice)
                    .list();
        }
    }
}
