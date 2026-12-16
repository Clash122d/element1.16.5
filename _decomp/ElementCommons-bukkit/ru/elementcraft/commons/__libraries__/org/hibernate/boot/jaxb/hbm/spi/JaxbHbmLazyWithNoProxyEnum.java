// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "LazyWithNoProxyEnum", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlEnum
public enum JaxbHbmLazyWithNoProxyEnum
{
    @XmlEnumValue("false")
    FALSE("false"), 
    @XmlEnumValue("no-proxy")
    NO_PROXY("no-proxy"), 
    @XmlEnumValue("proxy")
    PROXY("proxy");
    
    private final String value;
    
    private JaxbHbmLazyWithNoProxyEnum(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbHbmLazyWithNoProxyEnum fromValue(final String v) {
        for (final JaxbHbmLazyWithNoProxyEnum c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
