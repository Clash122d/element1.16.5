// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "PolymorphismEnum", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlEnum
public enum JaxbHbmPolymorphismEnum
{
    @XmlEnumValue("explicit")
    EXPLICIT("explicit"), 
    @XmlEnumValue("implicit")
    IMPLICIT("implicit");
    
    private final String value;
    
    private JaxbHbmPolymorphismEnum(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbHbmPolymorphismEnum fromValue(final String v) {
        for (final JaxbHbmPolymorphismEnum c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
