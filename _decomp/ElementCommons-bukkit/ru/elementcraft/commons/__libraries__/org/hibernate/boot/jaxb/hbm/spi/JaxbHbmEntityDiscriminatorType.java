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
@XmlType(name = "EntityDiscriminatorType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column", "formula" })
public class JaxbHbmEntityDiscriminatorType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmColumnType column;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String formula;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "force")
    protected Boolean force;
    @XmlAttribute(name = "formula")
    protected String formulaAttribute;
    @XmlAttribute(name = "insert")
    protected Boolean insert;
    @XmlAttribute(name = "length")
    protected Integer length;
    @XmlAttribute(name = "not-null")
    protected Boolean notNull;
    @XmlAttribute(name = "type")
    protected String type;
    
    public JaxbHbmColumnType getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbHbmColumnType value) {
        this.column = value;
    }
    
    public String getFormula() {
        return this.formula;
    }
    
    public void setFormula(final String value) {
        this.formula = value;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
    
    public boolean isForce() {
        return this.force != null && this.force;
    }
    
    public void setForce(final Boolean value) {
        this.force = value;
    }
    
    public String getFormulaAttribute() {
        return this.formulaAttribute;
    }
    
    public void setFormulaAttribute(final String value) {
        this.formulaAttribute = value;
    }
    
    public boolean isInsert() {
        return this.insert == null || this.insert;
    }
    
    public void setInsert(final Boolean value) {
        this.insert = value;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public void setLength(final Integer value) {
        this.length = value;
    }
    
    public boolean isNotNull() {
        return this.notNull == null || this.notNull;
    }
    
    public void setNotNull(final Boolean value) {
        this.notNull = value;
    }
    
    public String getType() {
        if (this.type == null) {
            return "string";
        }
        return this.type;
    }
    
    public void setType(final String value) {
        this.type = value;
    }
}
