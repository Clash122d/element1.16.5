// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.function.Function;

public class SelectableMappingExpressionConverter implements Function<SemanticQueryWalker, Expression>
{
    private final NavigablePath navigablePath;
    private final SelectableMapping selectableMapping;
    
    private SelectableMappingExpressionConverter(final NavigablePath navigablePath, final SelectableMapping selectableMapping) {
        this.navigablePath = navigablePath;
        this.selectableMapping = selectableMapping;
    }
    
    public static SqmSelection<Object> forSelectableMapping(final SqmFrom<?, ?> from, final SelectableMapping selectableMapping) {
        return new SqmSelection<Object>(new SqmSelfRenderingExpression<Object>(new SelectableMappingExpressionConverter(from.getNavigablePath(), selectableMapping), (SqmExpressible<Object>)selectableMapping.getJdbcMapping(), from.nodeBuilder()), from.nodeBuilder());
    }
    
    @Override
    public Expression apply(final SemanticQueryWalker semanticQueryWalker) {
        final SqmToSqlAstConverter converter = (SqmToSqlAstConverter)semanticQueryWalker;
        final TableGroup tableGroup = converter.getFromClauseAccess().getTableGroup(this.navigablePath);
        final Expression expression = converter.getCurrentProcessingState().getSqlExpressionResolver().resolveSqlExpression(tableGroup.getTableReference(this.selectableMapping.getContainingTableExpression()), this.selectableMapping);
        return new ExpressionDomainResultProducer(expression);
    }
}
