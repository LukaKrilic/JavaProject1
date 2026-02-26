/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.utilities;

import java.io.File;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

/**
 *
 * @author Luka
 */
public class JAXBUtils {

    private JAXBUtils() {
    }
    
    public static <T> void save(T t, String filename) throws JAXBException{
        JAXBContext context = JAXBContext.newInstance(t.getClass());
        Marshaller tito = context.createMarshaller();
        tito.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        tito.marshal(t, new File(filename));
    }
    public static <T> T load(Class<T> clazz, String filename) throws JAXBException{
        JAXBContext context = JAXBContext.newInstance(clazz);
        Unmarshaller toti = context.createUnmarshaller();
        return (T)toti.unmarshal(new File(filename));
    }
    
    
}
