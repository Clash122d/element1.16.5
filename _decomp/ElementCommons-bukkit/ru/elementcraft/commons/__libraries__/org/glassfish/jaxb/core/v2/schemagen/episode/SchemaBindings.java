// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.schemagen.episode;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

public interface SchemaBindings extends TypedXmlWriter
{
    @XmlAttribute
    void map(final boolean p0);
    
    @XmlElement("package")
    Package _package();
}
