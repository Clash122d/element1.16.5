// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.Builders;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class ImplicitFetchBuilderEntity implements ImplicitFetchBuilder
{
    private final NavigablePath fetchPath;
    private final ToOneAttributeMapping fetchable;
    private final Map<NavigablePath, FetchBuilder> fetchBuilders;
    
    public ImplicitFetchBuilderEntity(final NavigablePath fetchPath, final ToOneAttributeMapping fetchable, final DomainResultCreationState creationState) {
        this.fetchPath = fetchPath;
        this.fetchable = fetchable;
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(creationState);
        final Map.Entry<String, NavigablePath> relativePath = creationStateImpl.getCurrentRelativePath();
        final Function<String, FetchBuilder> fetchBuilderResolver = creationStateImpl.getCurrentExplicitFetchMementoResolver();
        final ForeignKeyDescriptor foreignKeyDescriptor = fetchable.getForeignKeyDescriptor();
        String associationKeyPropertyName;
        NavigablePath associationKeyFetchPath;
        if (fetchable.getReferencedPropertyName() == null) {
            associationKeyPropertyName = fetchable.getEntityMappingType().getIdentifierMapping().getPartName();
            associationKeyFetchPath = relativePath.getValue().append(associationKeyPropertyName);
        }
        else {
            associationKeyPropertyName = fetchable.getReferencedPropertyName();
            NavigablePath path = relativePath.getValue();
            for (final String part : associationKeyPropertyName.split("\\.")) {
                path = path.append(part);
            }
            associationKeyFetchPath = path;
        }
        final FetchBuilder explicitAssociationKeyFetchBuilder = fetchBuilderResolver.apply((String)relativePath.getKey() + "." + associationKeyPropertyName);
        Map<NavigablePath, FetchBuilder> fetchBuilders;
        if (explicitAssociationKeyFetchBuilder == null) {
            final MappingType partMappingType = foreignKeyDescriptor.getPartMappingType();
            if (partMappingType instanceof EmbeddableMappingType) {
                final EmbeddableMappingType embeddableValuedModelPart = (EmbeddableMappingType)partMappingType;
                final int size = embeddableValuedModelPart.getNumberOfFetchables();
                fetchBuilders = (Map<NavigablePath, FetchBuilder>)CollectionHelper.linkedMapOfSize(size);
                for (int i = 0; i < size; ++i) {
                    final Fetchable subFetchable = embeddableValuedModelPart.getFetchable(i);
                    final NavigablePath subFetchPath = associationKeyFetchPath.append(subFetchable.getFetchableName());
                    final FetchBuilder explicitFetchBuilder = fetchBuilderResolver.apply(subFetchPath.getFullPath());
                    if (explicitFetchBuilder == null) {
                        fetchBuilders.put(subFetchPath, Builders.implicitFetchBuilder(fetchPath, subFetchable, creationStateImpl));
                    }
                    else {
                        fetchBuilders.put(subFetchPath, explicitFetchBuilder);
                    }
                }
            }
            else {
                fetchBuilders = Collections.emptyMap();
            }
        }
        else {
            fetchBuilders = Collections.singletonMap(associationKeyFetchPath, explicitAssociationKeyFetchBuilder);
        }
        this.fetchBuilders = fetchBuilders;
    }
    
    private ImplicitFetchBuilderEntity(final ImplicitFetchBuilderEntity original) {
        this.fetchPath = original.fetchPath;
        this.fetchable = original.fetchable;
        Map<NavigablePath, FetchBuilder> fetchBuilders;
        if (original.fetchBuilders.isEmpty()) {
            fetchBuilders = Collections.emptyMap();
        }
        else {
            fetchBuilders = new HashMap<NavigablePath, FetchBuilder>(original.fetchBuilders.size());
            for (final Map.Entry<NavigablePath, FetchBuilder> entry : original.fetchBuilders.entrySet()) {
                fetchBuilders.put(entry.getKey(), entry.getValue().cacheKeyInstance());
            }
        }
        this.fetchBuilders = fetchBuilders;
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return new ImplicitFetchBuilderEntity(this);
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState creationState) {
        final Fetch fetch = parent.generateFetchableFetch(this.fetchable, fetchPath, this.fetchable.getMappedFetchOptions().getTiming(), false, null, creationState);
        return fetch;
    }
    
    @Override
    public void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
        this.fetchBuilders.forEach((k, v) -> consumer.accept(k.getLocalName(), v));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitFetchBuilderEntity that = (ImplicitFetchBuilderEntity)o;
        return this.fetchPath.equals(that.fetchPath) && this.fetchable.equals(that.fetchable) && this.fetchBuilders.equals(that.fetchBuilders);
    }
    
    @Override
    public int hashCode() {
        int result = this.fetchPath.hashCode();
        result = 31 * result + this.fetchable.hashCode();
        result = 31 * result + this.fetchBuilders.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "ImplicitFetchBuilderEntity(" + this.fetchPath;
    }
}
