// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "filter-alias-mapping-type", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "value" })
public class JaxbHbmFilterAliasMappingType implements Serializable
{
    @XmlValue
    protected String value;
    @XmlAttribute(name = "alias", required = true)
    protected String alias;
    @XmlAttribute(name = "table")
    protected String table;
    @XmlAttribute(name = "entity")
    protected String entity;
    
    public String getValue() {
        return this.value;
    }
    
    public void setValue(final String value) {
        this.value = value;
    }
    
    public String getAlias() {
        return this.alias;
    }
    
    public void setAlias(final String value) {
        this.alias = value;
    }
    
    public String getTable() {
        return this.table;
    }
    
    public void setTable(final String value) {
        this.table = value;
    }
    
    public String getEntity() {
        return this.entity;
    }
    
    public void setEntity(final String value) {
        this.entity = value;
    }
}
