package net.ilyas.presentation;

import net.ilyas.dao.DaoImpl;
import net.ilyas.metier.IMetierImpl;
import net.ilyas.net.ilyas.ext.DaoImplV2;

public class pres1 {
     public static void main(String [] args) {
         DaoImplV2 dao = new DaoImplV2();
         IMetierImpl metier = new IMetierImpl(dao);
         metier.setDao(dao);
         System.out.println("res="+metier.calcul());

    }
}
