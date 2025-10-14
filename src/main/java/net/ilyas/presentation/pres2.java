package net.ilyas.presentation;

import net.ilyas.dao.IDao;
import net.ilyas.metier.IMetier;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Scanner;

public class pres2 {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(new File("config.txt"));

        String daoClassName= sc.nextLine();
        Class cDao = Class.forName(daoClassName);
        IDao dao=(IDao) cDao.newInstance();

        String metierClassName= sc.nextLine();
        Class cMetier = Class.forName(metierClassName);
        IMetier metier = (IMetier) cMetier.getConstructor(IDao.class).newInstance(dao);
        Method setdao=cMetier.getDeclaredMethod("setDao",IDao.class);
        setdao.invoke(metier,dao);
        System.out.println("res="+metier.calcul());



    }
}
