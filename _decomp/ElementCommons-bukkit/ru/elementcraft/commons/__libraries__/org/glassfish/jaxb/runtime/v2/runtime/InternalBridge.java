// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.JAXBRIContext;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.Bridge;

abstract class InternalBridge<T> extends Bridge<T>
{
    protected InternalBridge(final JAXBContextImpl context) {
        super(context);
    }
    
    @Override
    public JAXBContextImpl getContext() {
        return this.context;
    }
    
    abstract void marshal(final T p0, final XMLSerializer p1) throws IOException, SAXException, XMLStreamException;
}
