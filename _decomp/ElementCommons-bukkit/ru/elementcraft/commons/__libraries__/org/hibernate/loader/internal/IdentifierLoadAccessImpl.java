// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EffectiveEntityGraph;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.IdentifierLoadAccess;

public class IdentifierLoadAccessImpl<T> implements IdentifierLoadAccess<T>, JavaType.CoercionContext
{
    private final LoadAccessContext context;
    private final EntityPersister entityPersister;
    private LockOptions lockOptions;
    private CacheMode cacheMode;
    private Boolean readOnly;
    private RootGraphImplementor<T> rootGraph;
    private GraphSemantic graphSemantic;
    private Set<String> enabledFetchProfiles;
    private Set<String> disabledFetchProfiles;
    
    public IdentifierLoadAccessImpl(final LoadAccessContext context, final EntityPersister entityPersister) {
        this.context = context;
        this.entityPersister = entityPersister;
    }
    
    @Override
    public final IdentifierLoadAccessImpl<T> with(final LockOptions lockOptions) {
        this.lockOptions = lockOptions;
        return this;
    }
    
    @Override
    public IdentifierLoadAccess<T> with(final CacheMode cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }
    
    @Override
    public IdentifierLoadAccess<T> withReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }
    
    @Override
    public IdentifierLoadAccess<T> with(final RootGraph<T> graph, final GraphSemantic semantic) {
        this.rootGraph = (RootGraphImplementor)graph;
        this.graphSemantic = semantic;
        return this;
    }
    
    @Override
    public final T getReference(final Object id) {
        return (T)this.perform(() -> this.doGetReference(id));
    }
    
    protected T perform(final Supplier<T> executor) {
        final SessionImplementor session = this.context.getSession();
        final CacheMode sessionCacheMode = session.getCacheMode();
        boolean cacheModeChanged = false;
        if (this.cacheMode != null && this.cacheMode != sessionCacheMode) {
            session.setCacheMode(this.cacheMode);
            cacheModeChanged = true;
        }
        try {
            final LoadQueryInfluencers influencers = session.getLoadQueryInfluencers();
            final HashSet<String> fetchProfiles = influencers.adjustFetchProfiles(this.disabledFetchProfiles, this.enabledFetchProfiles);
            final EffectiveEntityGraph effectiveEntityGraph = session.getLoadQueryInfluencers().applyEntityGraph(this.rootGraph, this.graphSemantic);
            try {
                return executor.get();
            }
            finally {
                effectiveEntityGraph.clear();
                influencers.setEnabledFetchProfileNames(fetchProfiles);
            }
        }
        finally {
            if (cacheModeChanged) {
                session.setCacheMode(sessionCacheMode);
            }
        }
    }
    
    protected T doGetReference(final Object id) {
        final SessionImplementor session = this.context.getSession();
        final SessionFactoryImplementor factory = session.getFactory();
        final EntityMappingType concreteType = this.entityPersister.resolveConcreteProxyTypeForId(id, session);
        return (T)this.getReference(this.coerceId(id, factory), session.asEventSource(), factory, concreteType.getEntityName(), this.isReadOnly(session));
    }
    
    private Boolean isReadOnly(final SessionImplementor session) {
        return (this.readOnly != null) ? this.readOnly : session.getLoadQueryInfluencers().getReadOnly();
    }
    
    @Override
    public final T load(final Object id) {
        return (T)this.perform(() -> this.doLoad(id));
    }
    
    @Override
    public Optional<T> loadOptional(final Object id) {
        return Optional.ofNullable((T)this.perform(() -> this.doLoad(id)));
    }
    
    protected final T doLoad(final Object id) {
        final SessionImplementor session = this.context.getSession();
        final Object result = this.load(this.coerceId(id, session.getFactory()), session.asEventSource(), this.entityPersister.getEntityName(), this.isReadOnly(session));
        this.initializeIfNecessary(result);
        return (T)result;
    }
    
    private Object getReference(final Object id, final EventSource eventSource, final SessionFactoryImplementor factory, final String entityName, final Boolean readOnly) {
        if (this.lockOptions != null) {
            final LoadEvent event = new LoadEvent(id, entityName, this.lockOptions, eventSource, readOnly);
            this.context.fireLoad(event, LoadEventListener.LOAD);
            return event.getResult();
        }
        final LoadEvent event = new LoadEvent(id, entityName, false, eventSource, readOnly);
        boolean success = false;
        try {
            this.context.fireLoad(event, LoadEventListener.LOAD);
            final Object result = event.getResult();
            if (result == null) {
                factory.getEntityNotFoundDelegate().handleEntityNotFound(entityName, id);
            }
            success = true;
            return result;
        }
        finally {
            this.context.afterOperation(success);
        }
    }
    
    private Object load(final Object id, final EventSource eventSource, final String entityName, final Boolean readOnly) {
        LoadEvent event;
        if (this.lockOptions != null) {
            event = new LoadEvent(id, entityName, this.lockOptions, eventSource, readOnly);
            this.context.fireLoad(event, LoadEventListener.GET);
        }
        else {
            event = new LoadEvent(id, entityName, false, eventSource, readOnly);
            boolean success = false;
            try {
                this.context.fireLoad(event, LoadEventListener.GET);
                success = true;
            }
            catch (final ObjectNotFoundException ex) {}
            finally {
                this.context.afterOperation(success);
            }
        }
        return event.getResult();
    }
    
    private Object coerceId(final Object id, final SessionFactoryImplementor factory) {
        if (isLoadByIdComplianceEnabled(factory)) {
            return id;
        }
        try {
            return this.entityPersister.getIdentifierMapping().getJavaType().coerce(id, this);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Argument '" + id + "' could not be converted to the identifier type of entity '" + this.entityPersister.getEntityName() + "' [" + e.getMessage(), (Throwable)e);
        }
    }
    
    private void initializeIfNecessary(final Object result) {
        if (result != null) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(result);
            if (lazyInitializer != null) {
                if (lazyInitializer.isUninitialized()) {
                    lazyInitializer.initialize();
                }
            }
            else {
                final BytecodeEnhancementMetadata enhancementMetadata = this.entityPersister.getEntityMetamodel().getBytecodeEnhancementMetadata();
                if (enhancementMetadata.isEnhancedForLazyLoading()) {
                    final BytecodeLazyAttributeInterceptor interceptor = enhancementMetadata.extractLazyInterceptor(result);
                    if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                        final EnhancementAsProxyLazinessInterceptor lazinessInterceptor = (EnhancementAsProxyLazinessInterceptor)interceptor;
                        lazinessInterceptor.forceInitialize(result, null);
                    }
                }
            }
        }
    }
    
    private static boolean isLoadByIdComplianceEnabled(final SessionFactoryImplementor factory) {
        return factory.getSessionFactoryOptions().getJpaCompliance().isLoadByIdComplianceEnabled();
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.context.getSession().getSessionFactory().getTypeConfiguration();
    }
    
    @Override
    public IdentifierLoadAccess<T> enableFetchProfile(final String profileName) {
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
    
    @Override
    public IdentifierLoadAccess<T> disableFetchProfile(final String profileName) {
        if (this.disabledFetchProfiles == null) {
            this.disabledFetchProfiles = new HashSet<String>();
        }
        this.disabledFetchProfiles.add(profileName);
        if (this.enabledFetchProfiles != null) {
            this.enabledFetchProfiles.remove(profileName);
        }
        return this;
    }
}
