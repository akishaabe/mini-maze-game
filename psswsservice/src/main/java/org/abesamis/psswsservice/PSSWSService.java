package org.abesamis.psswsservice;


import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

@WebService
@SOAPBinding(style = SOAPBinding.Style.RPC)
public interface PSSWSService {

    @WebMethod
    String publish(String topic, Object payload);
    @WebMethod  String subscribe(String topic, String recipientName);
    @WebMethod   Message[] getAllMessages(String recipientName);
    @WebMethod   String[] getAllSubscribers();
}
