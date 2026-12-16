// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ToolingHintType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "value" })
public class JaxbHbmToolingHintType implements Serializable
{
    @XmlValue
    protected String value;
    @XmlAttribute(name = "attribute", required = true)
    protected String name;
    @XmlAttribute(name = "inherit")
    protected Boolean inheritable;
    
    public String getValue() {
        return this.value;
    }
    
    public void setValue(final String value) {
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public boolean isInheritable() {
        return this.inheritable == null || this.inheritable;
    }
    
    public void setInheritable(final Boolean value) {
        this.inheritable = value;
    }
}
