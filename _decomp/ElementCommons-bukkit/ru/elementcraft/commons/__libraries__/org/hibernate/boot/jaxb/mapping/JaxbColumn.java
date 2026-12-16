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
@XmlType(name = "column", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "comment", "check", "_default", "read", "write" })
public class JaxbColumn implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String comment;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String check;
    @XmlElement(name = "default", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String _default;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String read;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String write;
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "unique")
    protected Boolean unique;
    @XmlAttribute(name = "nullable")
    protected Boolean nullable;
    @XmlAttribute(name = "insertable")
    protected Boolean insertable;
    @XmlAttribute(name = "updatable")
    protected Boolean updatable;
    @XmlAttribute(name = "column-definition")
    protected String columnDefinition;
    @XmlAttribute(name = "table")
    protected String table;
    @XmlAttribute(name = "length")
    protected Integer length;
    @XmlAttribute(name = "precision")
    protected Integer precision;
    @XmlAttribute(name = "scale")
    protected Integer scale;
    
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
    
    public String getDefault() {
        return this._default;
    }
    
    public void setDefault(final String value) {
        this._default = value;
    }
    
    public String getRead() {
        return this.read;
    }
    
    public void setRead(final String value) {
        this.read = value;
    }
    
    public String getWrite() {
        return this.write;
    }
    
    public void setWrite(final String value) {
        this.write = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public Boolean isUnique() {
        return this.unique;
    }
    
    public void setUnique(final Boolean value) {
        this.unique = value;
    }
    
    public Boolean isNullable() {
        return this.nullable;
    }
    
    public void setNullable(final Boolean value) {
        this.nullable = value;
    }
    
    public Boolean isInsertable() {
        return this.insertable;
    }
    
    public void setInsertable(final Boolean value) {
        this.insertable = value;
    }
    
    public Boolean isUpdatable() {
        return this.updatable;
    }
    
    public void setUpdatable(final Boolean value) {
        this.updatable = value;
    }
    
    public String getColumnDefinition() {
        return this.columnDefinition;
    }
    
    public void setColumnDefinition(final String value) {
        this.columnDefinition = value;
    }
    
    public String getTable() {
        return this.table;
    }
    
    public void setTable(final String value) {
        this.table = value;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public void setLength(final Integer value) {
        this.length = value;
    }
    
    public Integer getPrecision() {
        return this.precision;
    }
    
    public void setPrecision(final Integer value) {
        this.precision = value;
    }
    
    public Integer getScale() {
        return this.scale;
    }
    
    public void setScale(final Integer value) {
        this.scale = value;
    }
}
