package net.ilyas.metier;

import net.ilyas.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metier")
public class IMetierImpl implements IMetier {
    private IDao dao;

    public IMetierImpl (@Qualifier("d") IDao dao) {
        this.dao = dao;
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
