// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("attribute")
public interface LocalAttribute extends Annotated, AttributeType, FixedOrDefault, TypedXmlWriter
{
    @XmlAttribute
    LocalAttribute form(final String p0);
    
    @XmlAttribute
    LocalAttribute name(final String p0);
    
    @XmlAttribute
    LocalAttribute ref(final QName p0);
    
    @XmlAttribute
    LocalAttribute use(final String p0);
}
