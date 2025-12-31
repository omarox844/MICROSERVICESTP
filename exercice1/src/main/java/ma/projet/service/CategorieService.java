package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.util.HibernateUtil;

public class CategorieService extends AbstractService<Categorie> {
    public CategorieService() {
        super(HibernateUtil.getSessionFactory(), Categorie.class);
    }
}
