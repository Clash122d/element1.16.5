// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NaturalIdCacheType", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmNaturalIdCacheType implements Serializable
{
    @XmlAttribute(name = "region")
    protected String region;
    
    public String getRegion() {
        return this.region;
    }
    
    public void setRegion(final String value) {
        this.region = value;
    }
}
