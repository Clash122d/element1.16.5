// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "embeddable-instantiator-registration", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbEmbeddableInstantiatorRegistration implements Serializable
{
    @XmlAttribute(name = "embeddableClass", required = true)
    protected String embeddableClass;
    @XmlAttribute(name = "instantiator", required = true)
    protected String instantiator;
    
    public String getEmbeddableClass() {
        return this.embeddableClass;
    }
    
    public void setEmbeddableClass(final String value) {
        this.embeddableClass = value;
    }
    
    public String getInstantiator() {
        return this.instantiator;
    }
    
    public void setInstantiator(final String value) {
        this.instantiator = value;
    }
}
