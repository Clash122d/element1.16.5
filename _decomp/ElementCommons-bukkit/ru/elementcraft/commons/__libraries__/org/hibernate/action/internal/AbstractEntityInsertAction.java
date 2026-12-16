// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CachedNaturalIdValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Nullability;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.NonNullableTransientDependencies;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public abstract class AbstractEntityInsertAction extends EntityAction
{
    private transient Object[] state;
    private final boolean isVersionIncrementDisabled;
    private boolean isExecuted;
    private boolean areTransientReferencesNullified;
    
    protected AbstractEntityInsertAction(final Object id, final Object[] state, final Object instance, final boolean isVersionIncrementDisabled, final EntityPersister persister, final EventSource session) {
        super(session, id, instance, persister);
        this.state = state;
        this.isVersionIncrementDisabled = isVersionIncrementDisabled;
        this.isExecuted = false;
        this.areTransientReferencesNullified = false;
        if (id != null) {
            this.handleNaturalIdPreSaveNotifications();
        }
    }
    
    public Object[] getState() {
        return this.state;
    }
    
    public abstract boolean isEarlyInsert();
    
    public NonNullableTransientDependencies findNonNullableTransientEntities() {
        return ForeignKeys.findNonNullableTransientEntities(this.getPersister().getEntityName(), this.getInstance(), this.getState(), this.isEarlyInsert(), this.getSession());
    }
    
    protected final void nullifyTransientReferencesIfNotAlready() {
        if (!this.areTransientReferencesNullified) {
            new ForeignKeys.Nullifier(this.getInstance(), false, this.isEarlyInsert(), this.getSession(), this.getPersister()).nullifyTransientReferences(this.getState());
            new Nullability(this.getSession()).checkNullability(this.getState(), this.getPersister(), false);
            this.areTransientReferencesNullified = true;
        }
    }
    
    public final void makeEntityManaged() {
        this.nullifyTransientReferencesIfNotAlready();
        final Object version = Versioning.getVersion(this.getState(), this.getPersister());
        final PersistenceContext persistenceContextInternal = this.getSession().getPersistenceContextInternal();
        final EntityHolder entityHolder = persistenceContextInternal.addEntityHolder(this.getEntityKey(), this.getInstance());
        final EntityEntry entityEntry = persistenceContextInternal.addEntry(this.getInstance(), this.getPersister().isMutable() ? Status.MANAGED : Status.READ_ONLY, this.getState(), this.getRowId(), this.getEntityKey().getIdentifier(), version, LockMode.WRITE, this.isExecuted, this.getPersister(), this.isVersionIncrementDisabled);
        entityHolder.setEntityEntry(entityEntry);
        if (this.isEarlyInsert()) {
            this.addCollectionsByKeyToPersistenceContext(persistenceContextInternal, this.getState());
        }
    }
    
    protected void addCollectionsByKeyToPersistenceContext(final PersistenceContext persistenceContext, final Object[] objects) {
        for (int i = 0; i < objects.length; ++i) {
            final AttributeMapping attributeMapping = this.getPersister().getAttributeMapping(i);
            if (attributeMapping.isEmbeddedAttributeMapping()) {
                this.visitEmbeddedAttributeMapping(attributeMapping.asEmbeddedAttributeMapping(), objects[i], persistenceContext);
            }
            else if (attributeMapping.isPluralAttributeMapping()) {
                this.addCollectionKey(attributeMapping.asPluralAttributeMapping(), objects[i], persistenceContext);
            }
        }
    }
    
    private void visitEmbeddedAttributeMapping(final EmbeddedAttributeMapping attributeMapping, final Object object, final PersistenceContext persistenceContext) {
        if (object != null) {
            final EmbeddableMappingType descriptor = attributeMapping.getEmbeddableTypeDescriptor();
            final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = descriptor.findSubtypeBySubclass(object.getClass().getName());
            final AttributeMappingsList attributeMappings = descriptor.getAttributeMappings();
            for (int i = 0; i < attributeMappings.size(); ++i) {
                final AttributeMapping attribute = attributeMappings.get(i);
                if (concreteEmbeddableType.declaresAttribute(attribute)) {
                    if (attribute.isPluralAttributeMapping()) {
                        this.addCollectionKey(attribute.asPluralAttributeMapping(), descriptor.getValue(object, i), persistenceContext);
                    }
                    else if (attribute.isEmbeddedAttributeMapping()) {
                        this.visitEmbeddedAttributeMapping(attribute.asEmbeddedAttributeMapping(), descriptor.getValue(object, i), persistenceContext);
                    }
                }
            }
        }
    }
    
    private void addCollectionKey(final PluralAttributeMapping pluralAttributeMapping, final Object o, final PersistenceContext persistenceContext) {
        if (o instanceof PersistentCollection) {
            final CollectionPersister collectionPersister = pluralAttributeMapping.getCollectionDescriptor();
            final Object key = ((AbstractEntityPersister)this.getPersister()).getCollectionKey(collectionPersister, this.getInstance(), persistenceContext.getEntry(this.getInstance()), this.getSession());
            if (key != null) {
                final CollectionKey collectionKey = new CollectionKey(collectionPersister, key);
                persistenceContext.addCollectionByKey(collectionKey, (PersistentCollection<?>)o);
            }
        }
    }
    
    protected void markExecuted() {
        this.isExecuted = true;
    }
    
    protected abstract EntityKey getEntityKey();
    
    protected abstract Object getRowId();
    
    @Override
    public void afterDeserialize(final EventSource session) {
        super.afterDeserialize(session);
        if (session != null) {
            final EntityEntry entityEntry = session.getPersistenceContextInternal().getEntry(this.getInstance());
            this.state = entityEntry.getLoadedState();
        }
    }
    
    protected void handleNaturalIdPreSaveNotifications() {
        final NaturalIdMapping naturalIdMapping = this.getPersister().getNaturalIdMapping();
        if (naturalIdMapping != null) {
            this.getSession().getPersistenceContextInternal().getNaturalIdResolutions().manageLocalResolution(this.getId(), naturalIdMapping.extractNaturalIdFromEntityState(this.state), this.getPersister(), CachedNaturalIdValueSource.INSERT);
        }
    }
    
    public void handleNaturalIdPostSaveNotifications(final Object generatedId) {
        final NaturalIdMapping naturalIdMapping = this.getPersister().getNaturalIdMapping();
        if (naturalIdMapping != null) {
            final Object naturalIdValues = naturalIdMapping.extractNaturalIdFromEntityState(this.state);
            if (this.isEarlyInsert()) {
                this.getSession().getPersistenceContextInternal().getNaturalIdResolutions().manageLocalResolution(generatedId, naturalIdValues, this.getPersister(), CachedNaturalIdValueSource.INSERT);
            }
            this.getSession().getPersistenceContextInternal().getNaturalIdResolutions().manageSharedResolution(generatedId, naturalIdValues, null, this.getPersister(), CachedNaturalIdValueSource.INSERT);
        }
    }
}
