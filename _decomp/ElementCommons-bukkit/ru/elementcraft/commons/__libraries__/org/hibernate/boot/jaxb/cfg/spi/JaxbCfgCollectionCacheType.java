// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CollectionCacheType", namespace = "http://www.hibernate.org/xsd/orm/cfg")
public class JaxbCfgCollectionCacheType
{
    @XmlAttribute(name = "collection", required = true)
    protected String collection;
    @XmlAttribute(name = "region")
    protected String region;
    @XmlAttribute(name = "usage", required = true)
    protected JaxbCfgCacheUsageEnum usage;
    
    public String getCollection() {
        return this.collection;
    }
    
    public void setCollection(final String value) {
        this.collection = value;
    }
    
    public String getRegion() {
        return this.region;
    }
    
    public void setRegion(final String value) {
        this.region = value;
    }
    
    public JaxbCfgCacheUsageEnum getUsage() {
        return this.usage;
    }
    
    public void setUsage(final JaxbCfgCacheUsageEnum value) {
        this.usage = value;
    }
}
