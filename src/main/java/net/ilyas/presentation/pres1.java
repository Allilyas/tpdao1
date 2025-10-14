package net.ilyas.presentation;

import net.ilyas.dao.DaoImpl;
import net.ilyas.metier.IMetierImpl;

public class pres1 {
     public static void main() {
         DaoImpl dao = new DaoImpl();
         IMetierImpl metier = new IMetierImpl();
         metier.setDao(dao);
         System.out.println("res="+metier.calcul());

    }
}
