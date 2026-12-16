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
@XmlType(name = "entity-result", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "fieldResult" })
public class JaxbEntityResult implements Serializable
{
    @XmlElement(name = "field-result", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbFieldResult> fieldResult;
    @XmlAttribute(name = "entity-class", required = true)
    protected String entityClass;
    @XmlAttribute(name = "discriminator-column")
    protected String discriminatorColumn;
    
    public List<JaxbFieldResult> getFieldResult() {
        if (this.fieldResult == null) {
            this.fieldResult = new ArrayList<JaxbFieldResult>();
        }
        return this.fieldResult;
    }
    
    public String getEntityClass() {
        return this.entityClass;
    }
    
    public void setEntityClass(final String value) {
        this.entityClass = value;
    }
    
    public String getDiscriminatorColumn() {
        return this.discriminatorColumn;
    }
    
    public void setDiscriminatorColumn(final String value) {
        this.discriminatorColumn = value;
    }
}
