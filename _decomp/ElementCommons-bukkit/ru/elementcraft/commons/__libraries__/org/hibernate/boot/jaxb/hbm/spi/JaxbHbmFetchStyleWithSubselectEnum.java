// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnumValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "FetchStyleWithSubselectEnum", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlEnum
public enum JaxbHbmFetchStyleWithSubselectEnum
{
    @XmlEnumValue("join")
    JOIN("join"), 
    @XmlEnumValue("select")
    SELECT("select"), 
    @XmlEnumValue("subselect")
    SUBSELECT("subselect");
    
    private final String value;
    
    private JaxbHbmFetchStyleWithSubselectEnum(final String v) {
        this.value = v;
    }
    
    public String value() {
        return this.value;
    }
    
    public static JaxbHbmFetchStyleWithSubselectEnum fromValue(final String v) {
        for (final JaxbHbmFetchStyleWithSubselectEnum c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
