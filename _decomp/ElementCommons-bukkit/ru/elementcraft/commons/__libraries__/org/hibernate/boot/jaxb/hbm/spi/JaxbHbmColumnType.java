// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ColumnType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "comment" })
public class JaxbHbmColumnType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String comment;
    @XmlAttribute(name = "check")
    protected String check;
    @XmlAttribute(name = "default")
    protected String _default;
    @XmlAttribute(name = "index")
    protected String index;
    @XmlAttribute(name = "length")
    protected Integer length;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "not-null")
    protected Boolean notNull;
    @XmlAttribute(name = "precision")
    protected Integer precision;
    @XmlAttribute(name = "read")
    protected String read;
    @XmlAttribute(name = "scale")
    protected Integer scale;
    @XmlAttribute(name = "sql-type")
    protected String sqlType;
    @XmlAttribute(name = "unique")
    protected Boolean unique;
    @XmlAttribute(name = "unique-key")
    protected String uniqueKey;
    @XmlAttribute(name = "write")
    protected String write;
    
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
    
    public String getIndex() {
        return this.index;
    }
    
    public void setIndex(final String value) {
        this.index = value;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public void setLength(final Integer value) {
        this.length = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public Boolean isNotNull() {
        return this.notNull;
    }
    
    public void setNotNull(final Boolean value) {
        this.notNull = value;
    }
    
    public Integer getPrecision() {
        return this.precision;
    }
    
    public void setPrecision(final Integer value) {
        this.precision = value;
    }
    
    public String getRead() {
        return this.read;
    }
    
    public void setRead(final String value) {
        this.read = value;
    }
    
    public Integer getScale() {
        return this.scale;
    }
    
    public void setScale(final Integer value) {
        this.scale = value;
    }
    
    public String getSqlType() {
        return this.sqlType;
    }
    
    public void setSqlType(final String value) {
        this.sqlType = value;
    }
    
    public Boolean isUnique() {
        return this.unique;
    }
    
    public void setUnique(final Boolean value) {
        this.unique = value;
    }
    
    public String getUniqueKey() {
        return this.uniqueKey;
    }
    
    public void setUniqueKey(final String value) {
        this.uniqueKey = value;
    }
    
    public String getWrite() {
        return this.write;
    }
    
    public void setWrite(final String value) {
        this.write = value;
    }
}
