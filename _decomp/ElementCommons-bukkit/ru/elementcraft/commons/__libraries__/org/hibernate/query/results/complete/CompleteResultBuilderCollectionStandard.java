// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FromClauseAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class CompleteResultBuilderCollectionStandard implements CompleteResultBuilderCollection, NativeQuery.CollectionReturn
{
    private final String tableAlias;
    private final NavigablePath navigablePath;
    private final PluralAttributeMapping pluralAttributeDescriptor;
    private final String[] keyColumnNames;
    private final String[] indexColumnNames;
    private final String[] elementColumnNames;
    
    public CompleteResultBuilderCollectionStandard(final String tableAlias, final NavigablePath navigablePath, final PluralAttributeMapping pluralAttributeDescriptor) {
        this(tableAlias, navigablePath, pluralAttributeDescriptor, null, null, null);
    }
    
    public CompleteResultBuilderCollectionStandard(final String tableAlias, final NavigablePath navigablePath, final PluralAttributeMapping pluralAttributeDescriptor, final String[] keyColumnNames, final String[] indexColumnNames, final String[] elementColumnNames) {
        this.tableAlias = tableAlias;
        this.navigablePath = navigablePath;
        this.pluralAttributeDescriptor = pluralAttributeDescriptor;
        this.keyColumnNames = keyColumnNames;
        this.indexColumnNames = indexColumnNames;
        this.elementColumnNames = elementColumnNames;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.pluralAttributeDescriptor.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public String getTableAlias() {
        return this.tableAlias;
    }
    
    @Override
    public PluralAttributeMapping getPluralAttribute() {
        return this.pluralAttributeDescriptor;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public DomainResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final SessionFactoryImplementor sessionFactory = creationStateImpl.getSessionFactory();
        final FromClauseAccessImpl fromClauseAccess = creationStateImpl.getFromClauseAccess();
        final TableGroup rootTableGroup = this.pluralAttributeDescriptor.createRootTableGroup(false, this.navigablePath, this.tableAlias, new SqlAliasBaseConstant(this.tableAlias), null, creationStateImpl);
        fromClauseAccess.registerTableGroup(this.navigablePath, rootTableGroup);
        this.resolveSelections(rootTableGroup, this.pluralAttributeDescriptor.getKeyDescriptor(), this.keyColumnNames, jdbcResultsMetadata, creationStateImpl);
        if (this.pluralAttributeDescriptor.getIndexDescriptor() != null) {
            this.resolveSelections(rootTableGroup, this.pluralAttributeDescriptor.getIndexDescriptor(), this.indexColumnNames, jdbcResultsMetadata, creationStateImpl);
        }
        this.resolveSelections(rootTableGroup, this.pluralAttributeDescriptor.getElementDescriptor(), this.elementColumnNames, jdbcResultsMetadata, creationStateImpl);
        return this.pluralAttributeDescriptor.createDomainResult(this.navigablePath, rootTableGroup, null, domainResultCreationState);
    }
    
    private void resolveSelections(final TableGroup tableGroup, final ModelPart modelPart, final String[] columnNames, final JdbcValuesMetadata jdbcResultsMetadata, final DomainResultCreationStateImpl creationStateImpl) {
        final SelectableConsumer consumer = (selectionIndex, selectableMapping) -> {
            final String columnName = columnNames[selectionIndex];
            creationStateImpl.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, tableGroup.resolveTableReference(selectableMapping.getContainingTableExpression()), selectableMapping, columnName), selectableMapping.getJdbcMapping().getJdbcJavaType(), null, creationStateImpl.getSessionFactory().getTypeConfiguration());
            return;
        };
        if (modelPart instanceof EntityValuedModelPart) {
            final EntityMappingType entityMappingType = ((EntityValuedModelPart)modelPart).getEntityMappingType();
            int index = entityMappingType.getIdentifierMapping().forEachSelectable(consumer);
            if (entityMappingType.getDiscriminatorMapping() != null) {
                index += entityMappingType.getDiscriminatorMapping().forEachSelectable(index, consumer);
            }
            entityMappingType.forEachSelectable(index, consumer);
        }
        else {
            modelPart.forEachSelectable(consumer);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteResultBuilderCollectionStandard that = (CompleteResultBuilderCollectionStandard)o;
        return this.tableAlias.equals(that.tableAlias) && this.navigablePath.equals(that.navigablePath) && this.pluralAttributeDescriptor.equals(that.pluralAttributeDescriptor) && Arrays.equals(this.keyColumnNames, that.keyColumnNames) && Arrays.equals(this.indexColumnNames, that.indexColumnNames) && Arrays.equals(this.elementColumnNames, that.elementColumnNames);
    }
    
    @Override
    public int hashCode() {
        int result = this.tableAlias.hashCode();
        result = 31 * result + this.navigablePath.hashCode();
        result = 31 * result + this.pluralAttributeDescriptor.hashCode();
        result = 31 * result + Arrays.hashCode(this.keyColumnNames);
        result = 31 * result + Arrays.hashCode(this.indexColumnNames);
        result = 31 * result + Arrays.hashCode(this.elementColumnNames);
        return result;
    }
}
