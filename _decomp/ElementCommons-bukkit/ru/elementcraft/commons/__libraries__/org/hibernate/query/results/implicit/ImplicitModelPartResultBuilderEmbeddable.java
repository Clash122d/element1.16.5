// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderEmbeddable;

public class ImplicitModelPartResultBuilderEmbeddable implements ImplicitModelPartResultBuilder, ResultBuilderEmbeddable
{
    private final NavigablePath navigablePath;
    private final EmbeddableValuedModelPart modelPart;
    
    public ImplicitModelPartResultBuilderEmbeddable(final NavigablePath navigablePath, final EmbeddableValuedModelPart modelPart) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.modelPart.getJavaType().getJavaTypeClass();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public EmbeddableResult buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        creationStateImpl.disallowPositionalSelections();
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().resolveTableGroup(this.navigablePath, np -> {
            if (this.navigablePath.getParent() == null) {
                throw new IllegalStateException("Could not determine LHS for implicit embeddable result builder - " + this.navigablePath);
            }
            else {
                final TableGroup parentTableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(this.navigablePath.getParent());
                final TableGroupJoin tableGroupJoin = this.modelPart.createTableGroupJoin(this.navigablePath, parentTableGroup, null, null, SqlAstJoinType.INNER, true, false, creationStateImpl);
                parentTableGroup.addTableGroupJoin(tableGroupJoin);
                return tableGroupJoin.getJoinedGroup();
            }
        });
        return (EmbeddableResult)this.modelPart.createDomainResult(this.navigablePath, tableGroup, null, domainResultCreationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitModelPartResultBuilderEmbeddable that = (ImplicitModelPartResultBuilderEmbeddable)o;
        return this.navigablePath.equals(that.navigablePath) && this.modelPart.equals(that.modelPart);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.modelPart.hashCode();
        return result;
    }
}
