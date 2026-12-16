// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "uuid-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbUuidGenerator implements Serializable
{
    @XmlAttribute(name = "style", required = true)
    @XmlJavaTypeAdapter(Adapter20.class)
    protected UuidGenerator.Style style;
    
    public UuidGenerator.Style getStyle() {
        return this.style;
    }
    
    public void setStyle(final UuidGenerator.Style value) {
        this.style = value;
    }
}
