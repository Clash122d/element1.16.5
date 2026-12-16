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
@XmlType(name = "entity-listener", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "prePersist", "postPersist", "preRemove", "postRemove", "preUpdate", "postUpdate", "postLoad" })
public class JaxbEntityListener implements Serializable, LifecycleCallbackContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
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
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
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
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
}
