// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.NonAggregatedCompositeSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;

public class NonAggregatedCompositeValuedPathInterpretation<T> extends AbstractSqmPathInterpretation<T> implements SqlTupleContainer
{
    private final SqlTuple sqlExpression;
    
    public static <T> NonAggregatedCompositeValuedPathInterpretation<T> from(final NonAggregatedCompositeSimplePath<T> sqmPath, final SqmToSqlAstConverter converter, final SqmToSqlAstConverter sqlAstCreationState) {
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().findTableGroup(sqmPath.getLhs().getNavigablePath());
        final NonAggregatedIdentifierMapping mapping = (NonAggregatedIdentifierMapping)tableGroup.getModelPart().findSubPart(sqmPath.getReferencedPathSource().getPathName(), null);
        return new NonAggregatedCompositeValuedPathInterpretation<T>(mapping.toSqlExpression(tableGroup, converter.getCurrentClauseStack().getCurrent(), converter, converter), sqmPath.getNavigablePath(), mapping, tableGroup);
    }
    
    private NonAggregatedCompositeValuedPathInterpretation(final SqlTuple sqlExpression, final NavigablePath navigablePath, final ModelPart mapping, final TableGroup tableGroup) {
        super(navigablePath, mapping, tableGroup);
        this.sqlExpression = sqlExpression;
    }
    
    @Override
    public SqlTuple getSqlExpression() {
        return this.sqlExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.sqlExpression.accept(sqlTreeWalker);
    }
    
    @Override
    public SqlTuple getSqlTuple() {
        return this.sqlExpression;
    }
}
