// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "cascade-type", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "cascadeAll", "cascadePersist", "cascadeMerge", "cascadeRemove", "cascadeRefresh", "cascadeDetach", "cascadeDelete", "cascadeSaveUpdate", "cascadeReplicate", "cascadeLock" })
public class JaxbCascadeType implements Serializable
{
    @XmlElement(name = "cascade-all", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeAll;
    @XmlElement(name = "cascade-persist", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadePersist;
    @XmlElement(name = "cascade-merge", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeMerge;
    @XmlElement(name = "cascade-remove", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeRemove;
    @XmlElement(name = "cascade-refresh", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeRefresh;
    @XmlElement(name = "cascade-detach", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeDetach;
    @XmlElement(name = "cascade-delete", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeDelete;
    @XmlElement(name = "cascade-save-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeSaveUpdate;
    @XmlElement(name = "cascade-replicate", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeReplicate;
    @XmlElement(name = "cascade-lock", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadeLock;
    
    public JaxbEmptyType getCascadeAll() {
        return this.cascadeAll;
    }
    
    public void setCascadeAll(final JaxbEmptyType value) {
        this.cascadeAll = value;
    }
    
    public JaxbEmptyType getCascadePersist() {
        return this.cascadePersist;
    }
    
    public void setCascadePersist(final JaxbEmptyType value) {
        this.cascadePersist = value;
    }
    
    public JaxbEmptyType getCascadeMerge() {
        return this.cascadeMerge;
    }
    
    public void setCascadeMerge(final JaxbEmptyType value) {
        this.cascadeMerge = value;
    }
    
    public JaxbEmptyType getCascadeRemove() {
        return this.cascadeRemove;
    }
    
    public void setCascadeRemove(final JaxbEmptyType value) {
        this.cascadeRemove = value;
    }
    
    public JaxbEmptyType getCascadeRefresh() {
        return this.cascadeRefresh;
    }
    
    public void setCascadeRefresh(final JaxbEmptyType value) {
        this.cascadeRefresh = value;
    }
    
    public JaxbEmptyType getCascadeDetach() {
        return this.cascadeDetach;
    }
    
    public void setCascadeDetach(final JaxbEmptyType value) {
        this.cascadeDetach = value;
    }
    
    public JaxbEmptyType getCascadeDelete() {
        return this.cascadeDelete;
    }
    
    public void setCascadeDelete(final JaxbEmptyType value) {
        this.cascadeDelete = value;
    }
    
    public JaxbEmptyType getCascadeSaveUpdate() {
        return this.cascadeSaveUpdate;
    }
    
    public void setCascadeSaveUpdate(final JaxbEmptyType value) {
        this.cascadeSaveUpdate = value;
    }
    
    public JaxbEmptyType getCascadeReplicate() {
        return this.cascadeReplicate;
    }
    
    public void setCascadeReplicate(final JaxbEmptyType value) {
        this.cascadeReplicate = value;
    }
    
    public JaxbEmptyType getCascadeLock() {
        return this.cascadeLock;
    }
    
    public void setCascadeLock(final JaxbEmptyType value) {
        this.cascadeLock = value;
    }
}
