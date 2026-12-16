// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "cache-inclusion-type", namespace = "http://www.hibernate.org/xsd/orm/mapping")
@XmlEnum
public enum JaxbCacheInclusionType
{
    @XmlEnumValue("all")
    ALL("all"), 
    @XmlEnumValue("non-lazy")
    NON_LAZY("non-lazy");
    
    private final String value;
    
    private JaxbCacheInclusionType(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbCacheInclusionType fromValue(final String v) {
        for (final JaxbCacheInclusionType c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
