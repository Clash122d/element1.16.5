// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.property;

import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.XMLSerializer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JaxBeanInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeElementPropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JAXBContextImpl;

final class ArrayElementNodeProperty<BeanT, ListT, ItemT> extends ArrayElementProperty<BeanT, ListT, ItemT>
{
    public ArrayElementNodeProperty(final JAXBContextImpl p, final RuntimeElementPropertyInfo prop) {
        super(p, prop);
    }
    
    public void serializeItem(final JaxBeanInfo expected, final ItemT item, final XMLSerializer w) throws SAXException, IOException, XMLStreamException {
        if (item == null) {
            w.writeXsiNilTrue();
        }
        else {
            w.childAsXsiType(item, this.fieldName, expected, false);
        }
    }
}
