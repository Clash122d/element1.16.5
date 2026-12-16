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
@XmlType(name = "jdbc-type-registration", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbJdbcTypeRegistration implements Serializable
{
    @XmlAttribute(name = "code")
    protected Integer code;
    @XmlAttribute(name = "descriptor", required = true)
    protected String descriptor;
    
    public Integer getCode() {
        return this.code;
    }
    
    public void setCode(final Integer value) {
        this.code = value;
    }
    
    public String getDescriptor() {
        return this.descriptor;
    }
    
    public void setDescriptor(final String value) {
        this.descriptor = value;
    }
}
