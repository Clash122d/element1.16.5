// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTenantId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.LifecycleCallbackContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbAttributes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.AttributesContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPostLoad;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPostUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPreUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPostRemove;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPreRemove;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPostPersist;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPrePersist;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbManyToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbElementCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbeddedId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbId;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.LifecycleCallback;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTransient;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.PersistentAttribute;
import java.util.function.Function;

public final class PropertyMappingElementCollector
{
    public static final Function<PersistentAttribute, String> PERSISTENT_ATTRIBUTE_NAME;
    public static final Function<JaxbTransient, String> JAXB_TRANSIENT_NAME;
    static final Function<LifecycleCallback, String> LIFECYCLE_CALLBACK_NAME;
    private final String propertyName;
    private List<JaxbId> id;
    private List<JaxbEmbeddedId> embeddedId;
    private List<JaxbVersion> version;
    private List<JaxbBasic> basic;
    private List<JaxbEmbedded> embedded;
    private List<JaxbOneToOne> oneToOne;
    private List<JaxbManyToOne> manyToOne;
    private List<JaxbElementCollection> elementCollection;
    private List<JaxbOneToMany> oneToMany;
    private List<JaxbManyToMany> manyToMany;
    private List<JaxbTransient> _transient;
    private List<JaxbPrePersist> prePersist;
    private List<JaxbPostPersist> postPersist;
    private List<JaxbPreRemove> preRemove;
    private List<JaxbPostRemove> postRemove;
    private List<JaxbPreUpdate> preUpdate;
    private List<JaxbPostUpdate> postUpdate;
    private List<JaxbPostLoad> postLoad;
    
    public PropertyMappingElementCollector(final String propertyName) {
        this.propertyName = propertyName;
    }
    
    public boolean isEmpty() {
        return this.allNullOrEmpty(this.id, this.embeddedId, this.basic, this.version, this.manyToOne, this.oneToMany, this.oneToOne, this.manyToMany, this.elementCollection, this.embedded, this._transient, this.prePersist, this.postPersist, this.preRemove, this.postRemove, this.preUpdate, this.postUpdate, this.postLoad);
    }
    
    private boolean allNullOrEmpty(final List<?>... lists) {
        for (final List<?> list : lists) {
            if (list != null && !list.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    private <T> List<T> defaultToEmpty(final List<T> list) {
        return (list == null) ? Collections.emptyList() : list;
    }
    
    public void collectPersistentAttributesIfMatching(final AttributesContainer container) {
        if (container instanceof JaxbAttributes) {
            final JaxbAttributes jaxbAttributes = (JaxbAttributes)container;
            this.id = this.collectIfMatching(this.id, jaxbAttributes.getId(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.embeddedId = this.collectIfMatching(this.embeddedId, jaxbAttributes.getEmbeddedId(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
            this.version = this.collectIfMatching(this.version, jaxbAttributes.getVersion(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        }
        this.basic = this.collectIfMatching(this.basic, container.getBasicAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this.manyToOne = this.collectIfMatching(this.manyToOne, container.getManyToOneAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this.oneToMany = this.collectIfMatching(this.oneToMany, container.getOneToManyAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this.oneToOne = this.collectIfMatching(this.oneToOne, container.getOneToOneAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this.manyToMany = this.collectIfMatching(this.manyToMany, container.getManyToManyAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this.elementCollection = this.collectIfMatching(this.elementCollection, container.getElementCollectionAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this.embedded = this.collectIfMatching(this.embedded, container.getEmbeddedAttributes(), PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        this._transient = this.collectIfMatching(this._transient, container.getTransients(), PropertyMappingElementCollector.JAXB_TRANSIENT_NAME);
    }
    
    public void collectLifecycleCallbacksIfMatching(final LifecycleCallbackContainer container) {
        this.prePersist = this.collectIfMatching(this.prePersist, container.getPrePersist(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
        this.postPersist = this.collectIfMatching(this.postPersist, container.getPostPersist(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
        this.preRemove = this.collectIfMatching(this.preRemove, container.getPreRemove(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
        this.postRemove = this.collectIfMatching(this.postRemove, container.getPostRemove(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
        this.preUpdate = this.collectIfMatching(this.preUpdate, container.getPreUpdate(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
        this.postUpdate = this.collectIfMatching(this.postUpdate, container.getPostUpdate(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
        this.postLoad = this.collectIfMatching(this.postLoad, container.getPostLoad(), PropertyMappingElementCollector.LIFECYCLE_CALLBACK_NAME);
    }
    
    public void collectTenantIdIfMatching(final ManagedType managedType) {
        if (managedType instanceof JaxbEntity) {
            final JaxbTenantId tenantId = ((JaxbEntity)managedType).getTenantId();
            this.basic = this.collectIfMatching(this.basic, tenantId, PropertyMappingElementCollector.PERSISTENT_ATTRIBUTE_NAME);
        }
    }
    
    private <T> List<T> collectIfMatching(final List<T> collected, final List<T> candidates, final Function<? super T, String> nameGetter) {
        List<T> result = collected;
        for (final T candidate : candidates) {
            result = this.collectIfMatching(result, candidate, nameGetter);
        }
        return result;
    }
    
    private <T> List<T> collectIfMatching(final List<T> collected, final T candidate, final Function<? super T, String> nameGetter) {
        List<T> result = collected;
        if (candidate != null && this.propertyName.equals(nameGetter.apply(candidate))) {
            if (result == null) {
                result = new ArrayList<T>();
            }
            result.add(candidate);
        }
        return result;
    }
    
    public List<JaxbId> getId() {
        return this.defaultToEmpty(this.id);
    }
    
    public List<JaxbEmbeddedId> getEmbeddedId() {
        return this.defaultToEmpty(this.embeddedId);
    }
    
    public List<JaxbBasic> getBasic() {
        return this.defaultToEmpty(this.basic);
    }
    
    public List<JaxbVersion> getVersion() {
        return this.defaultToEmpty(this.version);
    }
    
    public List<JaxbManyToOne> getManyToOne() {
        return this.defaultToEmpty(this.manyToOne);
    }
    
    public List<JaxbOneToMany> getOneToMany() {
        return this.defaultToEmpty(this.oneToMany);
    }
    
    public List<JaxbOneToOne> getOneToOne() {
        return this.defaultToEmpty(this.oneToOne);
    }
    
    public List<JaxbManyToMany> getManyToMany() {
        return this.defaultToEmpty(this.manyToMany);
    }
    
    public List<JaxbElementCollection> getElementCollection() {
        return this.defaultToEmpty(this.elementCollection);
    }
    
    public List<JaxbEmbedded> getEmbedded() {
        return this.defaultToEmpty(this.embedded);
    }
    
    public List<JaxbTransient> getTransient() {
        return this.defaultToEmpty(this._transient);
    }
    
    public List<JaxbPrePersist> getPrePersist() {
        return this.defaultToEmpty(this.prePersist);
    }
    
    public List<JaxbPostPersist> getPostPersist() {
        return this.defaultToEmpty(this.postPersist);
    }
    
    public List<JaxbPreRemove> getPreRemove() {
        return this.defaultToEmpty(this.preRemove);
    }
    
    public List<JaxbPostRemove> getPostRemove() {
        return this.defaultToEmpty(this.postRemove);
    }
    
    public List<JaxbPreUpdate> getPreUpdate() {
        return this.defaultToEmpty(this.preUpdate);
    }
    
    public List<JaxbPostUpdate> getPostUpdate() {
        return this.defaultToEmpty(this.postUpdate);
    }
    
    public List<JaxbPostLoad> getPostLoad() {
        return this.defaultToEmpty(this.postLoad);
    }
    
    static {
        PERSISTENT_ATTRIBUTE_NAME = PersistentAttribute::getName;
        JAXB_TRANSIENT_NAME = JaxbTransient::getName;
        LIFECYCLE_CALLBACK_NAME = LifecycleCallback::getMethodName;
    }
}
