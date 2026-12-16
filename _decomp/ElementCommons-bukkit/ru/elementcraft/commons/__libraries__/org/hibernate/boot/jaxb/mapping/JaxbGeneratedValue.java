// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "generated-value", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbGeneratedValue implements Serializable
{
    @XmlAttribute(name = "strategy")
    @XmlJavaTypeAdapter(Adapter10.class)
    protected GenerationType strategy;
    @XmlAttribute(name = "generator")
    protected String generator;
    
    public GenerationType getStrategy() {
        return this.strategy;
    }
    
    public void setStrategy(final GenerationType value) {
        this.strategy = value;
    }
    
    public String getGenerator() {
        return this.generator;
    }
    
    public void setGenerator(final String value) {
        this.generator = value;
    }
}
