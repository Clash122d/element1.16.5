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
@XmlType(name = "composite-user-type-registration", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbCompositeUserTypeRegistration implements Serializable
{
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    @XmlAttribute(name = "descriptor", required = true)
    protected String descriptor;
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getDescriptor() {
        return this.descriptor;
    }
    
    public void setDescriptor(final String value) {
        this.descriptor = value;
    }
}
