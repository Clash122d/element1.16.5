// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import org.xml.sax.SAXException;

public interface ListIterator<E>
{
    boolean hasNext();
    
    E next() throws SAXException, JAXBException;
}
