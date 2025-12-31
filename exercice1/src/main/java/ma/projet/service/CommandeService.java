package ma.projet.service;

import java.time.LocalDate;
import java.util.List;
import ma.projet.classes.Commande;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

public class CommandeService extends AbstractService<Commande> {
    public CommandeService() {
        super(HibernateUtil.getSessionFactory(), Commande.class);
    }

    public List<Commande> findBetween(LocalDate start, LocalDate end) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "from Commande c where c.date between :start and :end",
                            Commande.class)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .list();
        }
    }
}
