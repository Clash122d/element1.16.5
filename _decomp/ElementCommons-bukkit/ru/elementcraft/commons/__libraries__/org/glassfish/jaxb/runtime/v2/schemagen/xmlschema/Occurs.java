// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

public interface Occurs extends TypedXmlWriter
{
    @XmlAttribute
    Occurs minOccurs(final int p0);
    
    @XmlAttribute
    Occurs maxOccurs(final String p0);
    
    @XmlAttribute
    Occurs maxOccurs(final int p0);
}
