// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "key-type", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column" })
public class JaxbHbmKeyType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmColumnType> column;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "foreign-key")
    protected String foreignKey;
    @XmlAttribute(name = "not-null")
    protected Boolean notNull;
    @XmlAttribute(name = "on-delete")
    protected JaxbHbmOnDeleteEnum onDelete;
    @XmlAttribute(name = "property-ref")
    protected String propertyRef;
    @XmlAttribute(name = "unique")
    protected Boolean unique;
    @XmlAttribute(name = "update")
    protected Boolean update;
    
    public List<JaxbHbmColumnType> getColumn() {
        if (this.column == null) {
            this.column = new ArrayList<JaxbHbmColumnType>();
        }
        return this.column;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
    
    public String getForeignKey() {
        return this.foreignKey;
    }
    
    public void setForeignKey(final String value) {
        this.foreignKey = value;
    }
    
    public Boolean isNotNull() {
        return this.notNull;
    }
    
    public void setNotNull(final Boolean value) {
        this.notNull = value;
    }
    
    public JaxbHbmOnDeleteEnum getOnDelete() {
        if (this.onDelete == null) {
            return JaxbHbmOnDeleteEnum.NOACTION;
        }
        return this.onDelete;
    }
    
    public void setOnDelete(final JaxbHbmOnDeleteEnum value) {
        this.onDelete = value;
    }
    
    public String getPropertyRef() {
        return this.propertyRef;
    }
    
    public void setPropertyRef(final String value) {
        this.propertyRef = value;
    }
    
    public Boolean isUnique() {
        return this.unique;
    }
    
    public void setUnique(final Boolean value) {
        this.unique = value;
    }
    
    public Boolean isUpdate() {
        return this.update;
    }
    
    public void setUpdate(final Boolean value) {
        this.update = value;
    }
}
