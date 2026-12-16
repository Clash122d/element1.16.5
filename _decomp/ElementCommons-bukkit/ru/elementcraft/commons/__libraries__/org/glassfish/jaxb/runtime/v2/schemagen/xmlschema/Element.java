// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

public interface Element extends Annotated, ComplexTypeHost, FixedOrDefault, SimpleTypeHost, TypedXmlWriter
{
    @XmlAttribute
    Element type(final QName p0);
    
    @XmlAttribute
    Element block(final String[] p0);
    
    @XmlAttribute
    Element block(final String p0);
    
    @XmlAttribute
    Element nillable(final boolean p0);
}
