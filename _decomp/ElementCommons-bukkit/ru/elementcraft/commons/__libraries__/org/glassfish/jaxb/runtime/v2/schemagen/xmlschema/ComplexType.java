// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("complexType")
public interface ComplexType extends Annotated, ComplexTypeModel, TypedXmlWriter
{
    @XmlAttribute("final")
    ComplexType _final(final String[] p0);
    
    @XmlAttribute("final")
    ComplexType _final(final String p0);
    
    @XmlAttribute
    ComplexType block(final String[] p0);
    
    @XmlAttribute
    ComplexType block(final String p0);
    
    @XmlAttribute("abstract")
    ComplexType _abstract(final boolean p0);
    
    @XmlAttribute
    ComplexType name(final String p0);
}
