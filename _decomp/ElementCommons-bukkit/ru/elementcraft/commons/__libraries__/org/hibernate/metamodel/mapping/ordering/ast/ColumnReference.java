// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.NullType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;

public class ColumnReference implements OrderingExpression, SequencePart
{
    private final String columnExpression;
    private final boolean isColumnExpressionFormula;
    
    public ColumnReference(final String columnExpression, final boolean isColumnExpressionFormula) {
        this.columnExpression = columnExpression;
        this.isColumnExpressionFormula = isColumnExpressionFormula;
    }
    
    public String getColumnExpression() {
        return this.columnExpression;
    }
    
    public boolean isColumnExpressionFormula() {
        return this.isColumnExpressionFormula;
    }
    
    @Override
    public Expression resolve(final QuerySpec ast, final TableGroup tableGroup, final String modelPartName, final SqlAstCreationState creationState) {
        final TableReference tableReference = this.getTableReference(tableGroup);
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlExpressionResolver();
        return sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, this.columnExpression, NullType.INSTANCE), sqlAstProcessingState -> new ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference(tableReference, this.columnExpression, this.isColumnExpressionFormula, null, null));
    }
    
    @Override
    public SequencePart resolvePathPart(final String name, final String identifier, final boolean isTerminal, final TranslationContext translationContext) {
        throw new UnsupportedMappingException("ColumnReference cannot be de-referenced");
    }
    
    @Override
    public void apply(final QuerySpec ast, final TableGroup tableGroup, final String collation, final String modelPartName, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        final Expression expression = this.resolve(ast, tableGroup, modelPartName, creationState);
        if (ast.hasSortSpecifications()) {
            for (final SortSpecification sortSpecification : ast.getSortSpecifications()) {
                if (sortSpecification.getSortExpression() == expression) {
                    return;
                }
            }
        }
        final Expression sortExpression = OrderingExpression.applyCollation(expression, collation, creationState);
        ast.addSortSpecification(new SortSpecification(sortExpression, sortOrder, nullPrecedence));
    }
    
    TableReference getTableReference(final TableGroup tableGroup) {
        final ModelPartContainer modelPart = tableGroup.getModelPart();
        if (!(modelPart instanceof PluralAttributeMapping)) {
            return null;
        }
        final PluralAttributeMapping pluralAttribute = (PluralAttributeMapping)modelPart;
        if (!pluralAttribute.getCollectionDescriptor().hasManyToManyOrdering()) {
            return tableGroup.getPrimaryTableReference();
        }
        final MappingType elementMappingType = pluralAttribute.getElementDescriptor().getPartMappingType();
        if (elementMappingType instanceof AbstractEntityPersister) {
            final AbstractEntityPersister abstractEntityPersister = (AbstractEntityPersister)elementMappingType;
            final int tableNumber = abstractEntityPersister.determineTableNumberForColumn(this.columnExpression);
            final String tableName = abstractEntityPersister.getTableName(tableNumber);
            return tableGroup.getTableReference(tableGroup.getNavigablePath(), tableName);
        }
        return tableGroup.getPrimaryTableReference();
    }
    
    @Override
    public String toDescriptiveText() {
        return "column reference (" + this.columnExpression;
    }
}
