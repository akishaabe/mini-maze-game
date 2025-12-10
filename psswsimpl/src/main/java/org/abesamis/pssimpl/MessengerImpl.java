package org.abesamis.pssimpl;

import org.abesamis.pssfx.Message;
import org.abesamis.pssfx.Messenger;
import org.abesamis.pssfx.Subscriber;

import org.abesamis.psswsservice.PSSWSService;

import javax.xml.namespace.QName;
import java.net.URL;
import jakarta.xml.ws.Service;
import java.util.Timer;
import java.util.TimerTask;

public class MessengerImpl extends TimerTask implements Messenger {
    Subscriber subscriber;
    final int waitsec = 1;
    PSSWSService pssService;
    Timer timer = new Timer(true);
    public MessengerImpl() throws Exception
    {
        init();
    }

    void init()throws Exception
    {
        URL url = new URL("http://localhost:8779/ws/PSS?wsdl");
        QName qname = new QName("http://psswsservice.abesamis.org/", "PSSWSServiceImplService");
        Service service = Service.create(url, qname);
        pssService  = service.getPort(PSSWSService.class);
    }

    @Override
    public void publish(Message message) throws Exception{
        String ret = pssService.publish(message.getTopic(),message.getPayload());
    }

    @Override
    public void subscribe(Subscriber subscriber, String topic)  throws Exception{
        this.subscriber = subscriber;
        String ret = pssService.subscribe(topic, subscriber.getSubscriberName());
        timer.scheduleAtFixedRate(this, 0, waitsec* 1000);
    }

    @Override
    public void run() {
        org.abesamis.psswsservice.Message[] messeages = pssService.getAllMessages(subscriber.getSubscriberName());
        for(int i=0; i<messeages.length; i++)
        {
            org.abesamis.pssfx.Message message =new org.abesamis.pssfx.Message ();
            message.setTopic(messeages[i].getTopic());
            message.setPayload(messeages[i].getPayload());
            subscriber.receive(message);
        }
        String[] subscribers = pssService.getAllSubscribers();
        subscriber.receive(subscribers);
    }
}
