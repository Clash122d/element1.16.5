// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.IdentifierLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EffectiveEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.NaturalIdResolutions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.LoaderLogging;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoadOptions;

public abstract class BaseNaturalIdLoadAccessImpl<T> implements NaturalIdLoadOptions
{
    private final LoadAccessContext context;
    private final EntityMappingType entityDescriptor;
    private LockOptions lockOptions;
    private boolean synchronizationEnabled;
    private Set<String> enabledFetchProfiles;
    private Set<String> disabledFetchProfiles;
    private RootGraphImplementor<T> rootGraph;
    private GraphSemantic graphSemantic;
    
    protected BaseNaturalIdLoadAccessImpl(final LoadAccessContext context, final EntityMappingType entityDescriptor) {
        this.synchronizationEnabled = true;
        this.context = context;
        this.entityDescriptor = entityDescriptor;
        if (entityDescriptor.getNaturalIdMapping() == null) {
            throw new HibernateException(String.format("Entity [%s] did not define a natural id", entityDescriptor.getEntityName()));
        }
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    public Object with(final RootGraph<T> graph, final GraphSemantic semantic) {
        this.rootGraph = (RootGraphImplementor)graph;
        this.graphSemantic = semantic;
        return this;
    }
    
    public Object enableFetchProfile(final String profileName) {
        if (!this.context.getSession().getFactory().containsFetchProfileDefinition(profileName)) {
            throw new UnknownProfileException(profileName);
        }
        if (this.enabledFetchProfiles == null) {
            this.enabledFetchProfiles = new HashSet<String>();
        }
        this.enabledFetchProfiles.add(profileName);
        if (this.disabledFetchProfiles != null) {
            this.disabledFetchProfiles.remove(profileName);
        }
        return this;
    }
    
    public Object disableFetchProfile(final String profileName) {
        if (this.disabledFetchProfiles == null) {
            this.disabledFetchProfiles = new HashSet<String>();
        }
        this.disabledFetchProfiles.add(profileName);
        if (this.enabledFetchProfiles != null) {
            this.enabledFetchProfiles.remove(profileName);
        }
        return this;
    }
    
    @Override
    public boolean isSynchronizationEnabled() {
        return this.synchronizationEnabled;
    }
    
    public BaseNaturalIdLoadAccessImpl<T> with(final LockOptions lockOptions) {
        this.lockOptions = lockOptions;
        return this;
    }
    
    protected void synchronizationEnabled(final boolean synchronizationEnabled) {
        this.synchronizationEnabled = synchronizationEnabled;
    }
    
    protected void performAnyNeededCrossReferenceSynchronizations() {
        if (!this.synchronizationEnabled) {
            return;
        }
        final NaturalIdMapping naturalIdMapping = this.entityDescriptor.getNaturalIdMapping();
        if (!naturalIdMapping.isMutable()) {
            return;
        }
        final SessionImplementor session = this.context.getSession();
        if (!session.isTransactionInProgress()) {
            return;
        }
        final PersistenceContext persistenceContext = this.context.getSession().getPersistenceContextInternal();
        final Collection<?> cachedPkResolutions = persistenceContext.getNaturalIdResolutions().getCachedPkResolutions(this.entityPersister());
        final boolean loggerDebugEnabled = LoaderLogging.LOADER_LOGGER.isDebugEnabled();
        for (final Object pk : cachedPkResolutions) {
            final EntityKey entityKey = this.context.getSession().generateEntityKey(pk, this.entityPersister());
            final Object entity = persistenceContext.getEntity(entityKey);
            final EntityEntry entry = persistenceContext.getEntry(entity);
            if (entry == null) {
                if (!loggerDebugEnabled) {
                    continue;
                }
                LoaderLogging.LOADER_LOGGER.debugf("Cached natural-id/pk resolution linked to null EntityEntry in persistence context : %s#%s", this.entityDescriptor.getEntityName(), pk);
            }
            else {
                if (!entry.requiresDirtyCheck(entity)) {
                    continue;
                }
                if (entry.getStatus() != Status.MANAGED) {
                    continue;
                }
                persistenceContext.getNaturalIdResolutions().handleSynchronization(pk, entity, this.entityPersister());
            }
        }
    }
    
    protected final T doGetReference(final Object normalizedNaturalIdValue) {
        this.performAnyNeededCrossReferenceSynchronizations();
        this.context.checkOpenOrWaitingForAutoClose();
        this.context.pulseTransactionCoordinator();
        final SessionImplementor session = this.context.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final Object cachedResolution = persistenceContext.getNaturalIdResolutions().findCachedIdByNaturalId(normalizedNaturalIdValue, this.entityPersister());
        if (cachedResolution == NaturalIdResolutions.INVALID_NATURAL_ID_REFERENCE) {
            return null;
        }
        if (cachedResolution != null) {
            return (T)this.getIdentifierLoadAccess().getReference(cachedResolution);
        }
        LoaderLogging.LOADER_LOGGER.debugf("Selecting entity identifier by natural-id for `#getReference` handling - %s : %s", this.entityPersister().getEntityName(), normalizedNaturalIdValue);
        final Object idFromDatabase = this.entityPersister().getNaturalIdLoader().resolveNaturalIdToId(normalizedNaturalIdValue, session);
        return (T)((idFromDatabase == null) ? null : this.getIdentifierLoadAccess().getReference(idFromDatabase));
    }
    
    protected final T doLoad(final Object normalizedNaturalIdValue) {
        this.performAnyNeededCrossReferenceSynchronizations();
        this.context.checkOpenOrWaitingForAutoClose();
        this.context.pulseTransactionCoordinator();
        final SessionImplementor session = this.context.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final Object cachedResolution = persistenceContext.getNaturalIdResolutions().findCachedIdByNaturalId(normalizedNaturalIdValue, this.entityPersister());
        if (cachedResolution == NaturalIdResolutions.INVALID_NATURAL_ID_REFERENCE) {
            return null;
        }
        final LoadQueryInfluencers influencers = session.getLoadQueryInfluencers();
        final HashSet<String> fetchProfiles = influencers.adjustFetchProfiles(this.disabledFetchProfiles, this.enabledFetchProfiles);
        final EffectiveEntityGraph effectiveEntityGraph = session.getLoadQueryInfluencers().applyEntityGraph(this.rootGraph, this.graphSemantic);
        try {
            final T loaded = (T)((cachedResolution != null) ? this.getIdentifierLoadAccess().load(cachedResolution) : this.entityPersister().getNaturalIdLoader().load(normalizedNaturalIdValue, this, session));
            if (loaded != null) {
                final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(loaded);
                final EntityEntry entry = (lazyInitializer != null) ? persistenceContext.getEntry(lazyInitializer.getImplementation()) : persistenceContext.getEntry(loaded);
                assert entry != null;
                if (entry.getStatus() == Status.DELETED) {
                    return null;
                }
            }
            return loaded;
        }
        finally {
            this.context.delayedAfterCompletion();
            effectiveEntityGraph.clear();
            influencers.setEnabledFetchProfileNames(fetchProfiles);
        }
    }
    
    protected final IdentifierLoadAccess<?> getIdentifierLoadAccess() {
        final IdentifierLoadAccessImpl<?> loadAccess = new IdentifierLoadAccessImpl<Object>(this.context, this.entityPersister());
        if (this.lockOptions != null) {
            loadAccess.with(this.lockOptions);
        }
        return loadAccess;
    }
    
    protected LoadAccessContext getContext() {
        return this.context;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    protected EntityPersister entityPersister() {
        return this.entityDescriptor.getEntityPersister();
    }
}
