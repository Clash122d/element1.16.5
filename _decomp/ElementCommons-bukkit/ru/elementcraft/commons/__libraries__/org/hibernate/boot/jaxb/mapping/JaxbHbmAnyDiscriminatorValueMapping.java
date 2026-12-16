// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hbm-any-discriminator-value-mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "correspondingEntityName" })
public class JaxbHbmAnyDiscriminatorValueMapping implements Serializable, DiscriminatorMapping
{
    @XmlValue
    protected String correspondingEntityName;
    @XmlAttribute(name = "value")
    protected String discriminatorValue;
    
    @Override
    public String getCorrespondingEntityName() {
        return this.correspondingEntityName;
    }
    
    public void setCorrespondingEntityName(final String value) {
        this.correspondingEntityName = value;
    }
    
    @Override
    public String getDiscriminatorValue() {
        return this.discriminatorValue;
    }
    
    public void setDiscriminatorValue(final String value) {
        this.discriminatorValue = value;
    }
}
