// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "CacheUsageEnum", namespace = "http://www.hibernate.org/xsd/orm/cfg")
@XmlEnum
public enum JaxbCfgCacheUsageEnum
{
    @XmlEnumValue("nonstrict-read-write")
    NONSTRICT_READ_WRITE("nonstrict-read-write"), 
    @XmlEnumValue("read-only")
    READ_ONLY("read-only"), 
    @XmlEnumValue("read-write")
    READ_WRITE("read-write"), 
    @XmlEnumValue("transactional")
    TRANSACTIONAL("transactional");
    
    private final String value;
    
    private JaxbCfgCacheUsageEnum(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbCfgCacheUsageEnum fromValue(final String v) {
        for (final JaxbCfgCacheUsageEnum c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
