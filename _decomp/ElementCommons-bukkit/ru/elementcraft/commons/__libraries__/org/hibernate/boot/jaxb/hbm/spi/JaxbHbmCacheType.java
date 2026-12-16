// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CacheType", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmCacheType implements Serializable
{
    @XmlAttribute(name = "include")
    protected JaxbHbmCacheInclusionEnum include;
    @XmlAttribute(name = "region")
    protected String region;
    @XmlAttribute(name = "usage", required = true)
    @XmlJavaTypeAdapter(Adapter2.class)
    protected AccessType usage;
    
    public JaxbHbmCacheInclusionEnum getInclude() {
        if (this.include == null) {
            return JaxbHbmCacheInclusionEnum.ALL;
        }
        return this.include;
    }
    
    public void setInclude(final JaxbHbmCacheInclusionEnum value) {
        this.include = value;
    }
    
    public String getRegion() {
        return this.region;
    }
    
    public void setRegion(final String value) {
        this.region = value;
    }
    
    public AccessType getUsage() {
        return this.usage;
    }
    
    public void setUsage(final AccessType value) {
        this.usage = value;
    }
}
