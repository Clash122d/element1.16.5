// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("annotation")
public interface Annotation extends TypedXmlWriter
{
    @XmlElement
    Appinfo appinfo();
    
    @XmlElement
    Documentation documentation();
    
    @XmlAttribute
    Annotation id(final String p0);
}
