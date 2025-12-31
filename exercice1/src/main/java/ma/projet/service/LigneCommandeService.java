package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.util.HibernateUtil;

public class LigneCommandeService extends AbstractService<LigneCommandeProduit> {
    public LigneCommandeService() {
        super(HibernateUtil.getSessionFactory(), LigneCommandeProduit.class);
    }
}
