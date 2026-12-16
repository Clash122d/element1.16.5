// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

public interface FixedOrDefault extends TypedXmlWriter
{
    @XmlAttribute("default")
    FixedOrDefault _default(final String p0);
    
    @XmlAttribute
    FixedOrDefault fixed(final String p0);
}
