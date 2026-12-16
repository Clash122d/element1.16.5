// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "mapped-superclass", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "idClass", "excludeDefaultListeners", "excludeSuperclassListeners", "entityListeners", "prePersist", "postPersist", "preRemove", "postRemove", "preUpdate", "postUpdate", "postLoad", "attributes" })
public class JaxbMappedSuperclass implements Serializable, EntityOrMappedSuperclass
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(name = "id-class", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbIdClass idClass;
    @XmlElement(name = "exclude-default-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType excludeDefaultListeners;
    @XmlElement(name = "exclude-superclass-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType excludeSuperclassListeners;
    @XmlElement(name = "entity-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEntityListeners entityListeners;
    @XmlElement(name = "pre-persist", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPrePersist prePersist;
    @XmlElement(name = "post-persist", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostPersist postPersist;
    @XmlElement(name = "pre-remove", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPreRemove preRemove;
    @XmlElement(name = "post-remove", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostRemove postRemove;
    @XmlElement(name = "pre-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPreUpdate preUpdate;
    @XmlElement(name = "post-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostUpdate postUpdate;
    @XmlElement(name = "post-load", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostLoad postLoad;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbAttributes attributes;
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "attribute-accessor")
    protected String attributeAccessor;
    @XmlAttribute(name = "metadata-complete")
    protected Boolean metadataComplete;
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public void setDescription(final String value) {
        this.description = value;
    }
    
    @Override
    public JaxbIdClass getIdClass() {
        return this.idClass;
    }
    
    @Override
    public void setIdClass(final JaxbIdClass value) {
        this.idClass = value;
    }
    
    @Override
    public JaxbEmptyType getExcludeDefaultListeners() {
        return this.excludeDefaultListeners;
    }
    
    @Override
    public void setExcludeDefaultListeners(final JaxbEmptyType value) {
        this.excludeDefaultListeners = value;
    }
    
    @Override
    public JaxbEmptyType getExcludeSuperclassListeners() {
        return this.excludeSuperclassListeners;
    }
    
    @Override
    public void setExcludeSuperclassListeners(final JaxbEmptyType value) {
        this.excludeSuperclassListeners = value;
    }
    
    @Override
    public JaxbEntityListeners getEntityListeners() {
        return this.entityListeners;
    }
    
    @Override
    public void setEntityListeners(final JaxbEntityListeners value) {
        this.entityListeners = value;
    }
    
    @Override
    public JaxbPrePersist getPrePersist() {
        return this.prePersist;
    }
    
    @Override
    public void setPrePersist(final JaxbPrePersist value) {
        this.prePersist = value;
    }
    
    @Override
    public JaxbPostPersist getPostPersist() {
        return this.postPersist;
    }
    
    @Override
    public void setPostPersist(final JaxbPostPersist value) {
        this.postPersist = value;
    }
    
    @Override
    public JaxbPreRemove getPreRemove() {
        return this.preRemove;
    }
    
    @Override
    public void setPreRemove(final JaxbPreRemove value) {
        this.preRemove = value;
    }
    
    @Override
    public JaxbPostRemove getPostRemove() {
        return this.postRemove;
    }
    
    @Override
    public void setPostRemove(final JaxbPostRemove value) {
        this.postRemove = value;
    }
    
    @Override
    public JaxbPreUpdate getPreUpdate() {
        return this.preUpdate;
    }
    
    @Override
    public void setPreUpdate(final JaxbPreUpdate value) {
        this.preUpdate = value;
    }
    
    @Override
    public JaxbPostUpdate getPostUpdate() {
        return this.postUpdate;
    }
    
    @Override
    public void setPostUpdate(final JaxbPostUpdate value) {
        this.postUpdate = value;
    }
    
    @Override
    public JaxbPostLoad getPostLoad() {
        return this.postLoad;
    }
    
    @Override
    public void setPostLoad(final JaxbPostLoad value) {
        this.postLoad = value;
    }
    
    @Override
    public JaxbAttributes getAttributes() {
        return this.attributes;
    }
    
    @Override
    public void setAttributes(final JaxbAttributes value) {
        this.attributes = value;
    }
    
    @Override
    public String getClazz() {
        return this.clazz;
    }
    
    @Override
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    @Override
    public AccessType getAccess() {
        return this.access;
    }
    
    @Override
    public void setAccess(final AccessType value) {
        this.access = value;
    }
    
    public String getAttributeAccessor() {
        return this.attributeAccessor;
    }
    
    public void setAttributeAccessor(final String value) {
        this.attributeAccessor = value;
    }
    
    @Override
    public Boolean isMetadataComplete() {
        return this.metadataComplete;
    }
    
    @Override
    public void setMetadataComplete(final Boolean value) {
        this.metadataComplete = value;
    }
}
