package net.ilyas.metier;

import net.ilyas.dao.IDao;

public class IMetierImpl implements IMetier {
    private IDao dao;

    public IMetierImpl(IDao dao) {
        this.dao = dao;
    }

    public IMetierImpl() {
    }

    @Override
    public double calcul() {
        double t =dao.getData();
        double res = t * 12 ;
        return res ;
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
