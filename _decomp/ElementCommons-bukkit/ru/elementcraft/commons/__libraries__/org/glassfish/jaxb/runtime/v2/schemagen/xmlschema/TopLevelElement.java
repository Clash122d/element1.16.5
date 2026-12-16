// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("element")
public interface TopLevelElement extends Element, TypedXmlWriter
{
    @XmlAttribute("final")
    TopLevelElement _final(final String[] p0);
    
    @XmlAttribute("final")
    TopLevelElement _final(final String p0);
    
    @XmlAttribute("abstract")
    TopLevelElement _abstract(final boolean p0);
    
    @XmlAttribute
    TopLevelElement substitutionGroup(final QName p0);
    
    @XmlAttribute
    TopLevelElement name(final String p0);
}
