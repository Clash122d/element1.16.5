// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "plural-fetch-mode", namespace = "http://www.hibernate.org/xsd/orm/mapping")
@XmlEnum
public enum JaxbPluralFetchMode
{
    SELECT, 
    JOIN, 
    SUBSELECT;
    
    public String value() {
        return this.name();
    }
    
    public static JaxbPluralFetchMode fromValue(final String v) {
        return valueOf(v);
    }
}
