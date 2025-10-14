package net.ilyas.presentation;

import net.ilyas.metier.IMetier;
import org.springframework.beans.factory.support.AbstractBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class presSpringAnnotation {
   public static void main(String[] args) {
       ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("net.ilyas");
       IMetier metier = applicationContext.getBean(IMetier.class);
       System.out.println("res="+metier.calcul());

   }

    }