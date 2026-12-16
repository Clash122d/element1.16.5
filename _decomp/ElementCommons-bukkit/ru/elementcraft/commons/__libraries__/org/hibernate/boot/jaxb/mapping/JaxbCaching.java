// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "caching", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbCaching implements Serializable
{
    @XmlAttribute(name = "include")
    protected JaxbCacheInclusionType include;
    @XmlAttribute(name = "region")
    protected String region;
    @XmlAttribute(name = "access", required = true)
    @XmlJavaTypeAdapter(Adapter15.class)
    protected AccessType access;
    
    public JaxbCacheInclusionType getInclude() {
        if (this.include == null) {
            return JaxbCacheInclusionType.ALL;
        }
        return this.include;
    }
    
    public void setInclude(final JaxbCacheInclusionType value) {
        this.include = value;
    }
    
    public String getRegion() {
        return this.region;
    }
    
    public void setRegion(final String value) {
        this.region = value;
    }
    
    public AccessType getAccess() {
        return this.access;
    }
    
    public void setAccess(final AccessType value) {
        this.access = value;
    }
}
