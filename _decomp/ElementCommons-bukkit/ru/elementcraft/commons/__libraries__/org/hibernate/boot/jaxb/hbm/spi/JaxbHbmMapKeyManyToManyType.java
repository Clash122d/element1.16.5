// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElements;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MapKeyManyToManyType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "columnOrFormula" })
public class JaxbHbmMapKeyManyToManyType implements Serializable
{
    @XmlElements({ @XmlElement(name = "column", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmColumnType.class), @XmlElement(name = "formula", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = String.class) })
    protected List<Serializable> columnOrFormula;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "entity-name")
    protected String entityName;
    @XmlAttribute(name = "foreign-key")
    protected String foreignKey;
    @XmlAttribute(name = "formula")
    protected String formulaAttribute;
    
    public List<Serializable> getColumnOrFormula() {
        if (this.columnOrFormula == null) {
            this.columnOrFormula = new ArrayList<Serializable>();
        }
        return this.columnOrFormula;
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String value) {
        this.entityName = value;
    }
    
    public String getForeignKey() {
        return this.foreignKey;
    }
    
    public void setForeignKey(final String value) {
        this.foreignKey = value;
    }
    
    public String getFormulaAttribute() {
        return this.formulaAttribute;
    }
    
    public void setFormulaAttribute(final String value) {
        this.formulaAttribute = value;
    }
}
