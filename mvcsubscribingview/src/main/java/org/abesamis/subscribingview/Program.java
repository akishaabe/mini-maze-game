package org.abesamis.subscribingview;


import org.abesamis.mvcshapesfx.MyShape;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Program {

    public static void main(String[] args) {
        Resource resource=new ClassPathResource("applicationContext.xml");
        BeanFactory factory=new XmlBeanFactory(resource);

        MyShape kirby= (MyShape) factory.getBean("kirby");


        SubscriberView subscriberView  = new SubscriberView();
        subscriberView.init(kirby);
        subscriberView.initUI();
    }

}