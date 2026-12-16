// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime;

import java.util.concurrent.Callable;
import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;

public abstract class IDResolver
{
    protected IDResolver() {
    }
    
    public void startDocument(final ValidationEventHandler eventHandler) throws SAXException {
    }
    
    public void endDocument() throws SAXException {
    }
    
    public abstract void bind(final String p0, final Object p1) throws SAXException;
    
    public abstract Callable<?> resolve(final String p0, final Class p1) throws SAXException;
}
