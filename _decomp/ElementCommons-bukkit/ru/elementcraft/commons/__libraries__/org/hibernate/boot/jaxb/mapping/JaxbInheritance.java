// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inheritance", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbInheritance implements Serializable
{
    @XmlAttribute(name = "strategy")
    @XmlJavaTypeAdapter(Adapter11.class)
    protected InheritanceType strategy;
    
    public InheritanceType getStrategy() {
        return this.strategy;
    }
    
    public void setStrategy(final InheritanceType value) {
        this.strategy = value;
    }
}
