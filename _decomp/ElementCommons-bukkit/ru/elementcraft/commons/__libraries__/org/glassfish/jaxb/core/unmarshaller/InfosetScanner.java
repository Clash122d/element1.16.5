// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.unmarshaller;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.unmarshaller.LocatorEx;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public interface InfosetScanner<XmlNode>
{
    void scan(final XmlNode p0) throws SAXException;
    
    void setContentHandler(final ContentHandler p0);
    
    ContentHandler getContentHandler();
    
    XmlNode getCurrentElement();
    
    LocatorEx getLocator();
}
