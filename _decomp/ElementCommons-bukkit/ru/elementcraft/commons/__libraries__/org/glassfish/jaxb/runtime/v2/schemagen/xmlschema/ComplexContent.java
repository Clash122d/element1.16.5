// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("complexContent")
public interface ComplexContent extends Annotated, TypedXmlWriter
{
    @XmlElement
    ComplexExtension extension();
    
    @XmlElement
    ComplexRestriction restriction();
    
    @XmlAttribute
    ComplexContent mixed(final boolean p0);
}
