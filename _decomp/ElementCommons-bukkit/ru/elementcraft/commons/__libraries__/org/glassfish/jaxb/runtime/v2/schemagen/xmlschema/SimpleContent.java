// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;

@XmlElement("simpleContent")
public interface SimpleContent extends Annotated, TypedXmlWriter
{
    @XmlElement
    SimpleExtension extension();
    
    @XmlElement
    SimpleRestriction restriction();
}
