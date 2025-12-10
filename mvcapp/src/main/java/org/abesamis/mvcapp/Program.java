package org.abesamis.mvcapp;

import org.abesamis.mvcshapeimpl.Kirby;
import org.abesamis.mvcshapesfx.Shape;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Program {

    static Kirby initKirby() {
        Kirby kirby = new Kirby();
        return kirby;
    }

    public static void main(String[] args) {
        // Load Kirby from Spring XML
        Resource resource = new ClassPathResource("applicationContext.xml");
        BeanFactory factory = new XmlBeanFactory(resource);

        Shape kirby = (Shape) factory.getBean("kirby");

        KirbyView kirbyView = new KirbyView();
        kirbyView.init(kirby);
        kirbyView.initUI();

        KirbyController kirbyController = new KirbyController();
        kirbyController.init(kirby, kirbyView);
        kirbyController.initUI();
    }
}
