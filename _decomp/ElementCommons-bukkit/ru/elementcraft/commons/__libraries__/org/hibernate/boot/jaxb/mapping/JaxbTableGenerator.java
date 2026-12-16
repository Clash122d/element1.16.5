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
@XmlType(name = "table-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "comment", "check", "uniqueConstraint", "index" })
public class JaxbTableGenerator implements Serializable, SchemaAware
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String comment;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String check;
    @XmlElement(name = "unique-constraint", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbUniqueConstraint> uniqueConstraint;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbIndex> index;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "table")
    protected String table;
    @XmlAttribute(name = "catalog")
    protected String catalog;
    @XmlAttribute(name = "schema")
    protected String schema;
    @XmlAttribute(name = "pk-column-name")
    protected String pkColumnName;
    @XmlAttribute(name = "value-column-name")
    protected String valueColumnName;
    @XmlAttribute(name = "pk-column-value")
    protected String pkColumnValue;
    @XmlAttribute(name = "initial-value")
    protected Integer initialValue;
    @XmlAttribute(name = "allocation-size")
    protected Integer allocationSize;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String value) {
        this.comment = value;
    }
    
    public String getCheck() {
        return this.check;
    }
    
    public void setCheck(final String value) {
        this.check = value;
    }
    
    public List<JaxbUniqueConstraint> getUniqueConstraint() {
        if (this.uniqueConstraint == null) {
            this.uniqueConstraint = new ArrayList<JaxbUniqueConstraint>();
        }
        return this.uniqueConstraint;
    }
    
    public List<JaxbIndex> getIndex() {
        if (this.index == null) {
            this.index = new ArrayList<JaxbIndex>();
        }
        return this.index;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getTable() {
        return this.table;
    }
    
    public void setTable(final String value) {
        this.table = value;
    }
    
    @Override
    public String getCatalog() {
        return this.catalog;
    }
    
    @Override
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    @Override
    public String getSchema() {
        return this.schema;
    }
    
    @Override
    public void setSchema(final String value) {
        this.schema = value;
    }
    
    public String getPkColumnName() {
        return this.pkColumnName;
    }
    
    public void setPkColumnName(final String value) {
        this.pkColumnName = value;
    }
    
    public String getValueColumnName() {
        return this.valueColumnName;
    }
    
    public void setValueColumnName(final String value) {
        this.valueColumnName = value;
    }
    
    public String getPkColumnValue() {
        return this.pkColumnValue;
    }
    
    public void setPkColumnValue(final String value) {
        this.pkColumnValue = value;
    }
    
    public Integer getInitialValue() {
        return this.initialValue;
    }
    
    public void setInitialValue(final Integer value) {
        this.initialValue = value;
    }
    
    public Integer getAllocationSize() {
        return this.allocationSize;
    }
    
    public void setAllocationSize(final Integer value) {
        this.allocationSize = value;
    }
}
