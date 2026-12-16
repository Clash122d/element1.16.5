// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("element")
public interface LocalElement extends Element, Occurs, TypedXmlWriter
{
    @XmlAttribute
    LocalElement form(final String p0);
    
    @XmlAttribute
    LocalElement name(final String p0);
    
    @XmlAttribute
    LocalElement ref(final QName p0);
}
