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
@XmlType(name = "AnyAssociationType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "metaValue", "column" })
public class JaxbHbmAnyAssociationType extends JaxbHbmToolingHintContainer implements Serializable, ToolingHintContainer
{
    @XmlElement(name = "meta-value", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmAnyValueMappingType> metaValue;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm", required = true)
    protected List<JaxbHbmColumnType> column;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "cascade")
    protected String cascade;
    @XmlAttribute(name = "id-type", required = true)
    protected String idType;
    @XmlAttribute(name = "index")
    protected String index;
    @XmlAttribute(name = "insert")
    protected Boolean insert;
    @XmlAttribute(name = "lazy")
    protected Boolean lazy;
    @XmlAttribute(name = "meta-type")
    protected String metaType;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "optimistic-lock")
    protected Boolean optimisticLock;
    @XmlAttribute(name = "update")
    protected Boolean update;
    
    public List<JaxbHbmAnyValueMappingType> getMetaValue() {
        if (this.metaValue == null) {
            this.metaValue = new ArrayList<JaxbHbmAnyValueMappingType>();
        }
        return this.metaValue;
    }
    
    public List<JaxbHbmColumnType> getColumn() {
        if (this.column == null) {
            this.column = new ArrayList<JaxbHbmColumnType>();
        }
        return this.column;
    }
    
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
    }
    
    public String getCascade() {
        return this.cascade;
    }
    
    public void setCascade(final String value) {
        this.cascade = value;
    }
    
    public String getIdType() {
        return this.idType;
    }
    
    public void setIdType(final String value) {
        this.idType = value;
    }
    
    public String getIndex() {
        return this.index;
    }
    
    public void setIndex(final String value) {
        this.index = value;
    }
    
    public boolean isInsert() {
        return this.insert == null || this.insert;
    }
    
    public void setInsert(final Boolean value) {
        this.insert = value;
    }
    
    public boolean isLazy() {
        return this.lazy != null && this.lazy;
    }
    
    public void setLazy(final Boolean value) {
        this.lazy = value;
    }
    
    public String getMetaType() {
        return this.metaType;
    }
    
    public void setMetaType(final String value) {
        this.metaType = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getNode() {
        return this.node;
    }
    
    public void setNode(final String value) {
        this.node = value;
    }
    
    public boolean isOptimisticLock() {
        return this.optimisticLock == null || this.optimisticLock;
    }
    
    public void setOptimisticLock(final Boolean value) {
        this.optimisticLock = value;
    }
    
    public boolean isUpdate() {
        return this.update == null || this.update;
    }
    
    public void setUpdate(final Boolean value) {
        this.update = value;
    }
}
