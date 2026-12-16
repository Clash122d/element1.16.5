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
@XmlType(name = "unique-constraint", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "columnName" })
public class JaxbUniqueConstraint implements Serializable
{
    @XmlElement(name = "column-name", namespace = "http://www.hibernate.org/xsd/orm/mapping", required = true)
    protected List<String> columnName;
    @XmlAttribute(name = "name")
    protected String name;
    
    public List<String> getColumnName() {
        if (this.columnName == null) {
            this.columnName = new ArrayList<String>();
        }
        return this.columnName;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
}
