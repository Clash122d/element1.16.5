// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "UnsavedValueVersionEnum", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlEnum
public enum JaxbHbmUnsavedValueVersionEnum
{
    @XmlEnumValue("negative")
    NEGATIVE("negative"), 
    @XmlEnumValue("null")
    NULL("null"), 
    @XmlEnumValue("undefined")
    UNDEFINED("undefined");
    
    private final String value;
    
    private JaxbHbmUnsavedValueVersionEnum(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbHbmUnsavedValueVersionEnum fromValue(final String v) {
        for (final JaxbHbmUnsavedValueVersionEnum c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
