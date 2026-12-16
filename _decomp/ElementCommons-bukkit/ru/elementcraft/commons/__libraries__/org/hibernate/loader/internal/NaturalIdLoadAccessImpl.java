// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdLoadAccess;

public class NaturalIdLoadAccessImpl<T> extends BaseNaturalIdLoadAccessImpl<T> implements NaturalIdLoadAccess<T>
{
    private final Map<String, Object> naturalIdParameters;
    
    public NaturalIdLoadAccessImpl(final LoadAccessContext context, final EntityMappingType entityDescriptor) {
        super(context, entityDescriptor);
        this.naturalIdParameters = new LinkedHashMap<String, Object>();
    }
    
    @Override
    public NaturalIdLoadAccessImpl<T> with(final LockOptions lockOptions) {
        return (NaturalIdLoadAccessImpl)super.with(lockOptions);
    }
    
    @Override
    public <X> NaturalIdLoadAccess<T> using(final SingularAttribute<? super T, X> attribute, final X value) {
        this.naturalIdParameters.put(attribute.getName(), value);
        return this;
    }
    
    @Override
    public NaturalIdLoadAccess<T> using(final String attributeName, final Object value) {
        this.naturalIdParameters.put(attributeName, value);
        return this;
    }
    
    @Override
    public NaturalIdLoadAccess<T> using(final Map<String, ?> mappings) {
        this.naturalIdParameters.putAll(mappings);
        return this;
    }
    
    @Deprecated
    @Override
    public NaturalIdLoadAccess<T> using(final Object... mappings) {
        final Map<String, Object> naturalIdParameters = this.naturalIdParameters;
        Objects.requireNonNull(naturalIdParameters);
        CollectionHelper.collectMapEntries(naturalIdParameters::put, mappings);
        return this;
    }
    
    @Override
    public NaturalIdLoadAccessImpl<T> setSynchronizationEnabled(final boolean synchronizationEnabled) {
        super.synchronizationEnabled(synchronizationEnabled);
        return this;
    }
    
    @Override
    public final T getReference() {
        return this.doGetReference(this.entityPersister().getNaturalIdMapping().normalizeInput(this.naturalIdParameters));
    }
    
    @Override
    public final T load() {
        return this.doLoad(this.entityPersister().getNaturalIdMapping().normalizeInput(this.naturalIdParameters));
    }
    
    @Override
    public Optional<T> loadOptional() {
        return Optional.ofNullable(this.load());
    }
    
    @Override
    public NaturalIdLoadAccess<T> with(final RootGraph<T> graph, final GraphSemantic semantic) {
        super.with(graph, semantic);
        return this;
    }
    
    @Override
    public NaturalIdLoadAccess<T> enableFetchProfile(final String profileName) {
        super.enableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public NaturalIdLoadAccess<T> disableFetchProfile(final String profileName) {
        super.enableFetchProfile(profileName);
        return this;
    }
}
