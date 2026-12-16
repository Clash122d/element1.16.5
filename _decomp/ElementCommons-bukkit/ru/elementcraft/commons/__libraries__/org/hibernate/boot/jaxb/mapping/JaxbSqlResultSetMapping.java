// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sql-result-set-mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "entityResult", "constructorResult", "columnResult" })
public class JaxbSqlResultSetMapping implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(name = "entity-result", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEntityResult> entityResult;
    @XmlElement(name = "constructor-result", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConstructorResult> constructorResult;
    @XmlElement(name = "column-result", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbColumnResult> columnResult;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public List<JaxbEntityResult> getEntityResult() {
        if (this.entityResult == null) {
            this.entityResult = new ArrayList<JaxbEntityResult>();
        }
        return this.entityResult;
    }
    
    public List<JaxbConstructorResult> getConstructorResult() {
        if (this.constructorResult == null) {
            this.constructorResult = new ArrayList<JaxbConstructorResult>();
        }
        return this.constructorResult;
    }
    
    public List<JaxbColumnResult> getColumnResult() {
        if (this.columnResult == null) {
            this.columnResult = new ArrayList<JaxbColumnResult>();
        }
        return this.columnResult;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
}
