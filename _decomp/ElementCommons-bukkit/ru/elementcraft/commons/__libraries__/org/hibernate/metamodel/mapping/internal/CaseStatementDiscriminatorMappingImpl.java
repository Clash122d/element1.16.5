// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.JoinedSubclassEntityPersister;
import java.util.LinkedHashMap;

public class CaseStatementDiscriminatorMappingImpl extends AbstractDiscriminatorMapping
{
    private final LinkedHashMap<String, TableDiscriminatorDetails> tableDiscriminatorDetailsMap;
    
    public CaseStatementDiscriminatorMappingImpl(final JoinedSubclassEntityPersister entityDescriptor, final String[] tableNames, final int[] notNullColumnTableNumbers, final String[] notNullColumnNames, final String[] discriminatorValues, final boolean[] discriminatorAbstract, final DiscriminatorType<?> incomingDiscriminatorType) {
        super(entityDescriptor, (DiscriminatorType<Object>)incomingDiscriminatorType, (BasicType<Object>)incomingDiscriminatorType.getUnderlyingJdbcMapping());
        this.tableDiscriminatorDetailsMap = new LinkedHashMap<String, TableDiscriminatorDetails>();
        for (int i = 0; i < discriminatorValues.length; ++i) {
            if (!discriminatorAbstract[i]) {
                final String tableName = tableNames[notNullColumnTableNumbers[i]];
                final String oneSubEntityColumn = notNullColumnNames[i];
                final String discriminatorValue = discriminatorValues[i];
                this.tableDiscriminatorDetailsMap.put(tableName, new TableDiscriminatorDetails(tableName, oneSubEntityColumn, this.getUnderlyingJdbcMapping().getJavaTypeDescriptor().wrap(discriminatorValue, null)));
            }
        }
    }
    
    @Override
    public boolean hasPhysicalColumn() {
        return false;
    }
    
    @Override
    public DomainResult createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        this.resolveSubTypeTableReferences(tableGroup, navigablePath);
        return super.createDomainResult(navigablePath, tableGroup, resultVariable, creationState);
    }
    
    @Override
    public BasicFetch<?> generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath());
        this.resolveSubTypeTableReferences(tableGroup, fetchablePath);
        return super.generateFetch(fetchParent, fetchablePath, fetchTiming, selected, resultVariable, creationState);
    }
    
    private void resolveSubTypeTableReferences(final TableGroup tableGroup, final NavigablePath navigablePath) {
        final EntityMappingType entityDescriptor = (EntityMappingType)tableGroup.getModelPart().getPartMappingType();
        for (final EntityMappingType subMappingType : entityDescriptor.getSubMappingTypes()) {
            tableGroup.getTableReference(navigablePath, subMappingType.getMappedTableDetails().getTableName(), true);
        }
    }
    
    @Override
    public Expression resolveSqlExpression(final NavigablePath navigablePath, final JdbcMapping jdbcMappingToUse, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        final SqlExpressionResolver expressionResolver = creationState.getSqlExpressionResolver();
        return expressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableGroup.getPrimaryTableReference(), this.getSelectionExpression(), jdbcMappingToUse), sqlAstProcessingState -> this.createCaseSearchedExpression(tableGroup));
    }
    
    private Expression createCaseSearchedExpression(final TableGroup entityTableGroup) {
        return new CaseStatementDiscriminatorExpression(entityTableGroup);
    }
    
    @Override
    public String getCustomReadExpression() {
        return null;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return null;
    }
    
    @Override
    public String getColumnDefinition() {
        return null;
    }
    
    @Override
    public Long getLength() {
        return null;
    }
    
    @Override
    public Integer getPrecision() {
        return null;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return null;
    }
    
    @Override
    public Integer getScale() {
        return null;
    }
    
    @Override
    public boolean isNullable() {
        return false;
    }
    
    @Override
    public boolean isInsertable() {
        return false;
    }
    
    @Override
    public boolean isUpdateable() {
        return false;
    }
    
    @Override
    public boolean isPartitioned() {
        return false;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.getEntityDescriptor().getMappedTableDetails().getTableName();
    }
    
    @Override
    public String getSelectionExpression() {
        return "{discriminator}";
    }
    
    @Override
    public boolean isFormula() {
        return false;
    }
    
    private static class TableDiscriminatorDetails
    {
        private final String tableName;
        private final String checkColumnName;
        private final Object discriminatorValue;
        
        public TableDiscriminatorDetails(final String tableName, final String checkColumnName, final Object discriminatorValue) {
            this.tableName = tableName;
            this.checkColumnName = checkColumnName;
            this.discriminatorValue = discriminatorValue;
        }
        
        Object getDiscriminatorValue() {
            return this.discriminatorValue;
        }
        
        String getCheckColumnName() {
            return this.checkColumnName;
        }
        
        @Override
        public String toString() {
            return "TableDiscriminatorDetails(`" + this.tableName + "." + this.checkColumnName + "` = " + this.discriminatorValue;
        }
    }
    
    public final class CaseStatementDiscriminatorExpression implements SelfRenderingExpression
    {
        private final TableGroup entityTableGroup;
        CaseSearchedExpression caseSearchedExpression;
        
        public CaseStatementDiscriminatorExpression(final TableGroup entityTableGroup) {
            this.entityTableGroup = entityTableGroup;
        }
        
        public List<TableReference> getUsedTableReferences() {
            final ArrayList<TableReference> usedTableReferences = new ArrayList<TableReference>(CaseStatementDiscriminatorMappingImpl.this.tableDiscriminatorDetailsMap.size());
            CaseStatementDiscriminatorMappingImpl.this.tableDiscriminatorDetailsMap.forEach((tableName, tableDiscriminatorDetails) -> {
                final TableReference tableReference = this.entityTableGroup.getTableReference(this.entityTableGroup.getNavigablePath(), tableName, false);
                if (tableReference != null) {
                    usedTableReferences.add(tableReference);
                }
                return;
            });
            return usedTableReferences;
        }
        
        @Override
        public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
            if (this.caseSearchedExpression == null) {
                this.caseSearchedExpression = new CaseSearchedExpression(CaseStatementDiscriminatorMappingImpl.this);
                CaseStatementDiscriminatorMappingImpl.this.tableDiscriminatorDetailsMap.forEach((tableName, tableDiscriminatorDetails) -> {
                    final TableReference tableReference = this.entityTableGroup.getTableReference(this.entityTableGroup.getNavigablePath(), tableName, false);
                    if (tableReference == null) {
                        return;
                    }
                    else {
                        new NullnessPredicate(new ColumnReference(tableReference, tableDiscriminatorDetails.getCheckColumnName(), false, null, CaseStatementDiscriminatorMappingImpl.this.getJdbcMapping()), true);
                        final NullnessPredicate nullnessPredicate;
                        final Predicate predicate = nullnessPredicate;
                        this.caseSearchedExpression.when(predicate, new QueryLiteral<Object>(tableDiscriminatorDetails.getDiscriminatorValue(), CaseStatementDiscriminatorMappingImpl.this.getUnderlyingJdbcMapping()));
                        return;
                    }
                });
            }
            this.caseSearchedExpression.accept(walker);
        }
        
        @Override
        public JdbcMappingContainer getExpressionType() {
            return CaseStatementDiscriminatorMappingImpl.this;
        }
    }
}
