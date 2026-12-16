// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatedAssociationAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class ImplicitFetchBuilderDiscriminatedAssociation implements ImplicitFetchBuilder
{
    private final NavigablePath fetchPath;
    private final DiscriminatedAssociationAttributeMapping fetchable;
    
    public ImplicitFetchBuilderDiscriminatedAssociation(final NavigablePath fetchPath, final DiscriminatedAssociationAttributeMapping fetchable, final DomainResultCreationState creationState) {
        this.fetchPath = fetchPath;
        this.fetchable = fetchable;
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState creationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(creationState);
        creationStateImpl.getFromClauseAccess().resolveTableGroup(fetchPath, navigablePath -> {
            final TableGroup parentTableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(parent.getNavigablePath());
            final TableGroupJoin tableGroupJoin = this.fetchable.createTableGroupJoin(fetchPath, parentTableGroup, null, null, SqlAstJoinType.INNER, true, false, creationStateImpl);
            parentTableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        return parent.generateFetchableFetch(this.fetchable, fetchPath, this.fetchable.getTiming(), false, null, creationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitFetchBuilderDiscriminatedAssociation that = (ImplicitFetchBuilderDiscriminatedAssociation)o;
        return this.fetchPath.equals(that.fetchPath) && this.fetchable.equals(that.fetchable);
    }
    
    @Override
    public int hashCode() {
        int result = this.fetchPath.hashCode();
        result = 31 * result + this.fetchable.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "ImplicitFetchBuilderDiscriminatedAssociation(" + this.fetchPath;
    }
}
