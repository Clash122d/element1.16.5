// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "OuterJoinEnum", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlEnum
public enum JaxbHbmOuterJoinEnum
{
    @XmlEnumValue("auto")
    AUTO("auto"), 
    @XmlEnumValue("false")
    FALSE("false"), 
    @XmlEnumValue("true")
    TRUE("true");
    
    private final String value;
    
    private JaxbHbmOuterJoinEnum(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbHbmOuterJoinEnum fromValue(final String v) {
        for (final JaxbHbmOuterJoinEnum c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
