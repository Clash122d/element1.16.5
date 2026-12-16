// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.CollapsedStringAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntityCacheType", namespace = "http://www.hibernate.org/xsd/orm/cfg")
public class JaxbCfgEntityCacheType
{
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    @XmlAttribute(name = "include")
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    protected String include;
    @XmlAttribute(name = "region")
    protected String region;
    @XmlAttribute(name = "usage", required = true)
    protected JaxbCfgCacheUsageEnum usage;
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getInclude() {
        if (this.include == null) {
            return "all";
        }
        return this.include;
    }
    
    public void setInclude(final String value) {
        this.include = value;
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
