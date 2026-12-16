// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class CompleteFetchBuilderEntityValuedModelPart implements CompleteFetchBuilder, ModelPartReferenceEntity
{
    private final NavigablePath navigablePath;
    private final EntityValuedFetchable modelPart;
    private final List<String> columnAliases;
    
    public CompleteFetchBuilderEntityValuedModelPart(final NavigablePath navigablePath, final EntityValuedFetchable modelPart, final List<String> columnAliases) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
        this.columnAliases = columnAliases;
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return new CompleteFetchBuilderEntityValuedModelPart(this.navigablePath, this.modelPart, List.copyOf((Collection<? extends String>)this.columnAliases));
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public EntityValuedFetchable getReferencedPart() {
        return this.modelPart;
    }
    
    @Override
    public List<String> getColumnAliases() {
        return this.columnAliases;
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        assert fetchPath.equals(this.navigablePath);
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(this.navigablePath.getParent());
        this.modelPart.forEachSelectable((selectionIndex, selectableMapping) -> {
            final TableReference tableReference = tableGroup.resolveTableReference(this.navigablePath, (ValuedModelPart)this.modelPart, selectableMapping.getContainingTableExpression());
            final String columnAlias = this.columnAliases.get(selectionIndex);
            creationStateImpl.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, tableReference, selectableMapping, columnAlias), selectableMapping.getJdbcMapping().getJdbcJavaType(), null, creationStateImpl.getSessionFactory().getTypeConfiguration());
            return;
        });
        return parent.generateFetchableFetch(this.modelPart, fetchPath, FetchTiming.DELAYED, true, null, domainResultCreationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteFetchBuilderEntityValuedModelPart that = (CompleteFetchBuilderEntityValuedModelPart)o;
        return this.navigablePath.equals(that.navigablePath) && this.modelPart.equals(that.modelPart) && this.columnAliases.equals(that.columnAliases);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.modelPart.hashCode();
        result = 31 * result + this.columnAliases.hashCode();
        return result;
    }
}
