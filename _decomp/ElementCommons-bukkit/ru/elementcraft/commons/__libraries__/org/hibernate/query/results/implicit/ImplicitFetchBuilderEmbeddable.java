// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.Builders;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class ImplicitFetchBuilderEmbeddable implements ImplicitFetchBuilder
{
    private final NavigablePath fetchPath;
    private final EmbeddableValuedFetchable fetchable;
    private final Map<NavigablePath, FetchBuilder> fetchBuilders;
    
    public ImplicitFetchBuilderEmbeddable(final NavigablePath fetchPath, final EmbeddableValuedFetchable fetchable, final DomainResultCreationState creationState) {
        this.fetchPath = fetchPath;
        this.fetchable = fetchable;
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(creationState);
        final Map.Entry<String, NavigablePath> relativePath = creationStateImpl.getCurrentRelativePath();
        final Function<String, FetchBuilder> fetchBuilderResolver = creationStateImpl.getCurrentExplicitFetchMementoResolver();
        final int size = fetchable.getNumberOfFetchables();
        final Map<NavigablePath, FetchBuilder> fetchBuilders = (Map<NavigablePath, FetchBuilder>)CollectionHelper.linkedMapOfSize(size);
        for (int i = 0; i < size; ++i) {
            final Fetchable subFetchable = fetchable.getFetchable(i);
            final NavigablePath subFetchPath = relativePath.getValue().append(subFetchable.getFetchableName());
            final FetchBuilder explicitFetchBuilder = fetchBuilderResolver.apply(subFetchPath.getFullPath());
            if (explicitFetchBuilder == null) {
                fetchBuilders.put(subFetchPath, Builders.implicitFetchBuilder(fetchPath, subFetchable, creationStateImpl));
            }
            else {
                fetchBuilders.put(subFetchPath, explicitFetchBuilder);
            }
        }
        this.fetchBuilders = fetchBuilders;
    }
    
    private ImplicitFetchBuilderEmbeddable(final ImplicitFetchBuilderEmbeddable original) {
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
        return new ImplicitFetchBuilderEmbeddable(this);
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState creationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(creationState);
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().resolveTableGroup(fetchPath, navigablePath -> {
            final TableGroup parentTableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(parent.getNavigablePath());
            final TableGroupJoin tableGroupJoin = this.fetchable.createTableGroupJoin(fetchPath, parentTableGroup, null, null, SqlAstJoinType.INNER, true, false, creationStateImpl);
            parentTableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        final Fetch fetch = parent.generateFetchableFetch(this.fetchable, fetchPath, FetchTiming.IMMEDIATE, true, null, creationState);
        return fetch;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitFetchBuilderEmbeddable that = (ImplicitFetchBuilderEmbeddable)o;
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
        return "ImplicitFetchBuilderEmbeddable(" + this.fetchPath;
    }
    
    @Override
    public void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
        this.fetchBuilders.forEach((k, v) -> consumer.accept(k.getLocalName(), v));
    }
}
