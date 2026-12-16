// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.LoaderLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SimpleNaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.SimpleNaturalIdLoadAccess;

public class SimpleNaturalIdLoadAccessImpl<T> extends BaseNaturalIdLoadAccessImpl<T> implements SimpleNaturalIdLoadAccess<T>
{
    private final boolean hasSimpleNaturalId;
    
    public SimpleNaturalIdLoadAccessImpl(final LoadAccessContext context, final EntityMappingType entityDescriptor) {
        super(context, entityDescriptor);
        if (!(this.hasSimpleNaturalId = (entityDescriptor.getNaturalIdMapping() instanceof SimpleNaturalIdMapping))) {
            LoaderLogging.LOADER_LOGGER.debugf("Entity [%s] did not define a simple natural id", entityDescriptor.getEntityName());
        }
    }
    
    @Override
    public LockOptions getLockOptions() {
        return super.getLockOptions();
    }
    
    @Override
    public boolean isSynchronizationEnabled() {
        return super.isSynchronizationEnabled();
    }
    
    @Override
    public final SimpleNaturalIdLoadAccessImpl<T> with(final LockOptions lockOptions) {
        return (SimpleNaturalIdLoadAccessImpl)super.with(lockOptions);
    }
    
    @Override
    public SimpleNaturalIdLoadAccessImpl<T> setSynchronizationEnabled(final boolean synchronizationEnabled) {
        super.synchronizationEnabled(synchronizationEnabled);
        return this;
    }
    
    @Override
    public T getReference(final Object naturalIdValue) {
        this.verifySimplicity(naturalIdValue);
        return this.doGetReference(this.entityPersister().getNaturalIdMapping().normalizeInput(naturalIdValue));
    }
    
    @Override
    public T load(final Object naturalIdValue) {
        this.verifySimplicity(naturalIdValue);
        return this.doLoad(this.entityPersister().getNaturalIdMapping().normalizeInput(naturalIdValue));
    }
    
    private void verifySimplicity(final Object naturalIdValue) {
        assert naturalIdValue != null;
        if (this.hasSimpleNaturalId) {
            return;
        }
        if (naturalIdValue.getClass().isArray()) {
            return;
        }
        if (naturalIdValue instanceof List || naturalIdValue instanceof Map) {
            return;
        }
        throw new HibernateException(String.format(Locale.ROOT, "Cannot interpret natural-id value [%s] for compound natural-id: %s", naturalIdValue, this.entityPersister().getEntityName()));
    }
    
    @Override
    public Optional<T> loadOptional(final Object naturalIdValue) {
        return Optional.ofNullable(this.load(naturalIdValue));
    }
    
    @Override
    public SimpleNaturalIdLoadAccess<T> with(final RootGraph<T> graph, final GraphSemantic semantic) {
        super.with(graph, semantic);
        return this;
    }
    
    @Override
    public SimpleNaturalIdLoadAccess<T> withLoadGraph(final RootGraph<T> graph) {
        return super.withLoadGraph(graph);
    }
    
    @Override
    public SimpleNaturalIdLoadAccess<T> enableFetchProfile(final String profileName) {
        super.enableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public SimpleNaturalIdLoadAccess<T> disableFetchProfile(final String profileName) {
        super.enableFetchProfile(profileName);
        return this;
    }
}
