package net.ilyas.presentation;


import net.ilyas.metier.IMetier;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.swing.*;

public class presSpringXML {
     public static void main(String[] args) {
         ApplicationContext springContext =
                 new ClassPathXmlApplicationContext("config.xml");
         IMetier metier=  springContext.getBean(IMetier.class);
         System.out.println("res="+metier.calcul());

    }


}
