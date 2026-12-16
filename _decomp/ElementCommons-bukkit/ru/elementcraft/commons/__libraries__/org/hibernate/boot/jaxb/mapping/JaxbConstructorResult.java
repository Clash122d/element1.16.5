// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "constructor-result", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "column" })
public class JaxbConstructorResult implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", required = true)
    protected List<JaxbColumnResult> column;
    @XmlAttribute(name = "target-class", required = true)
    protected String targetClass;
    
    public List<JaxbColumnResult> getColumn() {
        if (this.column == null) {
            this.column = new ArrayList<JaxbColumnResult>();
        }
        return this.column;
    }
    
    public String getTargetClass() {
        return this.targetClass;
    }
    
    public void setTargetClass(final String value) {
        this.targetClass = value;
    }
}
