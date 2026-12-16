// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSeeAlso;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntityBaseDefinition", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlSeeAlso({ JaxbHbmRootEntityType.class, JaxbHbmSubclassEntityBaseDefinition.class })
public abstract class JaxbHbmEntityBaseDefinition extends JaxbHbmToolingHintContainer implements Serializable, EntityInfo
{
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "entity-name")
    protected String entityName;
    @XmlAttribute(name = "abstract")
    protected Boolean _abstract;
    @XmlAttribute(name = "lazy")
    protected Boolean lazy;
    @XmlAttribute(name = "proxy")
    protected String proxy;
    @XmlAttribute(name = "batch-size")
    protected Integer batchSize;
    @XmlAttribute(name = "dynamic-insert")
    protected Boolean dynamicInsert;
    @XmlAttribute(name = "dynamic-update")
    protected Boolean dynamicUpdate;
    @XmlAttribute(name = "select-before-update")
    protected Boolean selectBeforeUpdate;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "persister")
    protected String persister;
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @Override
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String value) {
        this.entityName = value;
    }
    
    @Override
    public Boolean isAbstract() {
        return this._abstract;
    }
    
    public void setAbstract(final Boolean value) {
        this._abstract = value;
    }
    
    @Override
    public Boolean isLazy() {
        return this.lazy;
    }
    
    public void setLazy(final Boolean value) {
        this.lazy = value;
    }
    
    @Override
    public String getProxy() {
        return this.proxy;
    }
    
    public void setProxy(final String value) {
        this.proxy = value;
    }
    
    @Override
    public int getBatchSize() {
        if (this.batchSize == null) {
            return -1;
        }
        return this.batchSize;
    }
    
    public void setBatchSize(final Integer value) {
        this.batchSize = value;
    }
    
    @Override
    public boolean isDynamicInsert() {
        return this.dynamicInsert != null && this.dynamicInsert;
    }
    
    public void setDynamicInsert(final Boolean value) {
        this.dynamicInsert = value;
    }
    
    @Override
    public boolean isDynamicUpdate() {
        return this.dynamicUpdate != null && this.dynamicUpdate;
    }
    
    public void setDynamicUpdate(final Boolean value) {
        this.dynamicUpdate = value;
    }
    
    @Override
    public boolean isSelectBeforeUpdate() {
        return this.selectBeforeUpdate != null && this.selectBeforeUpdate;
    }
    
    public void setSelectBeforeUpdate(final Boolean value) {
        this.selectBeforeUpdate = value;
    }
    
    public String getNode() {
        return this.node;
    }
    
    public void setNode(final String value) {
        this.node = value;
    }
    
    @Override
    public String getPersister() {
        return this.persister;
    }
    
    public void setPersister(final String value) {
        this.persister = value;
    }
}
