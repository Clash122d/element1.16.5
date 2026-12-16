// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "custom-loader", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbCustomLoader implements Serializable
{
    @XmlAttribute(name = "query-ref", required = true)
    protected String queryRef;
    
    public String getQueryRef() {
        return this.queryRef;
    }
    
    public void setQueryRef(final String value) {
        this.queryRef = value;
    }
}
