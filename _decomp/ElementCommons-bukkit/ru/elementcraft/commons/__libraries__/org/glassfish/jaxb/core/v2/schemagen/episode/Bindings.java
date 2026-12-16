// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.schemagen.episode;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("bindings")
public interface Bindings extends TypedXmlWriter
{
    @XmlElement
    Bindings bindings();
    
    @XmlElement("class")
    Klass klass();
    
    Klass typesafeEnumClass();
    
    @XmlElement
    SchemaBindings schemaBindings();
    
    @XmlAttribute
    void scd(final String p0);
    
    @XmlAttribute
    void version(final String p0);
}
