// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

public interface EntityOrMappedSuperclass extends ManagedType, LifecycleCallbackContainer
{
    JaxbIdClass getIdClass();
    
    void setIdClass(final JaxbIdClass p0);
    
    JaxbEmptyType getExcludeDefaultListeners();
    
    void setExcludeDefaultListeners(final JaxbEmptyType p0);
    
    JaxbEmptyType getExcludeSuperclassListeners();
    
    void setExcludeSuperclassListeners(final JaxbEmptyType p0);
    
    JaxbEntityListeners getEntityListeners();
    
    void setEntityListeners(final JaxbEntityListeners p0);
    
    JaxbPrePersist getPrePersist();
    
    void setPrePersist(final JaxbPrePersist p0);
    
    JaxbPostPersist getPostPersist();
    
    void setPostPersist(final JaxbPostPersist p0);
    
    JaxbPreRemove getPreRemove();
    
    void setPreRemove(final JaxbPreRemove p0);
    
    JaxbPostRemove getPostRemove();
    
    void setPostRemove(final JaxbPostRemove p0);
    
    JaxbPreUpdate getPreUpdate();
    
    void setPreUpdate(final JaxbPreUpdate p0);
    
    JaxbPostUpdate getPostUpdate();
    
    void setPostUpdate(final JaxbPostUpdate p0);
    
    JaxbPostLoad getPostLoad();
    
    void setPostLoad(final JaxbPostLoad p0);
    
    JaxbAttributes getAttributes();
    
    void setAttributes(final JaxbAttributes p0);
}
