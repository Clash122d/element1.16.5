// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sequence-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description" })
public class JaxbSequenceGenerator implements Serializable, SchemaAware
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "sequence-name")
    protected String sequenceName;
    @XmlAttribute(name = "catalog")
    protected String catalog;
    @XmlAttribute(name = "schema")
    protected String schema;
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
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getSequenceName() {
        return this.sequenceName;
    }
    
    public void setSequenceName(final String value) {
        this.sequenceName = value;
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
