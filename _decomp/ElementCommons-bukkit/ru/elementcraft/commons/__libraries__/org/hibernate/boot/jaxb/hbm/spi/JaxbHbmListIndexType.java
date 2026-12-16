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
@XmlType(name = "ListIndexType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column" })
public class JaxbHbmListIndexType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmColumnType column;
    @XmlAttribute(name = "base")
    protected String base;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    
    public JaxbHbmColumnType getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbHbmColumnType value) {
        this.column = value;
    }
    
    public String getBase() {
        if (this.base == null) {
            return "0";
        }
        return this.base;
    }
    
    public void setBase(final String value) {
        this.base = value;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
}
