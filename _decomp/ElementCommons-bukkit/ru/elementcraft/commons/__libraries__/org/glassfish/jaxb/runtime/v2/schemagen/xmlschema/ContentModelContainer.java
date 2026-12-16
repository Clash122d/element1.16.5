// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

public interface ContentModelContainer extends TypedXmlWriter
{
    @XmlElement
    LocalElement element();
    
    @XmlElement
    Any any();
    
    @XmlElement
    ExplicitGroup all();
    
    @XmlElement
    ExplicitGroup sequence();
    
    @XmlElement
    ExplicitGroup choice();
}
