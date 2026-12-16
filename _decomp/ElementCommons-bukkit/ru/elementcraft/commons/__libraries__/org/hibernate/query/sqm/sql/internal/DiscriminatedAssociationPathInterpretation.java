// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;

public class DiscriminatedAssociationPathInterpretation<T> extends AbstractSqmPathInterpretation<T> implements SqlTupleContainer, Assignable
{
    private final SqlTuple sqlTuple;
    
    public static <T> DiscriminatedAssociationPathInterpretation<T> from(final SqmAnyValuedSimplePath<T> sqmPath, final SqmToSqlAstConverter converter) {
        final TableGroup tableGroup = converter.getFromClauseAccess().findTableGroup(sqmPath.getLhs().getNavigablePath());
        final DiscriminatedAssociationModelPart mapping = (DiscriminatedAssociationModelPart)tableGroup.getModelPart().findSubPart(sqmPath.getReferencedPathSource().getPathName(), null);
        final List<Expression> tupleExpressions = new ArrayList<Expression>();
        mapping.forEachSelectable((selectionIndex, selectableMapping) -> {
            final TableReference tableReference = tableGroup.resolveTableReference(sqmPath.getNavigablePath(), selectableMapping.getContainingTableExpression());
            final Expression expression = converter.getSqlExpressionResolver().resolveSqlExpression(tableReference, selectableMapping);
            tupleExpressions.add(expression);
            return;
        });
        return new DiscriminatedAssociationPathInterpretation<T>(sqmPath.getNavigablePath(), mapping, tableGroup, new SqlTuple(tupleExpressions, mapping));
    }
    
    private DiscriminatedAssociationPathInterpretation(final NavigablePath navigablePath, final ModelPart mapping, final TableGroup tableGroup, final SqlTuple sqlTuple) {
        super(navigablePath, mapping, tableGroup);
        this.sqlTuple = sqlTuple;
    }
    
    @Override
    public SqlTuple getSqlExpression() {
        return this.sqlTuple;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.sqlTuple.accept(sqlTreeWalker);
    }
    
    @Override
    public SqlTuple getSqlTuple() {
        return this.sqlTuple;
    }
    
    @Override
    public List<ColumnReference> getColumnReferences() {
        final ArrayList obj;
        final List<ColumnReference> results = obj = new ArrayList();
        Objects.requireNonNull(obj);
        this.visitColumnReferences((Consumer<ColumnReference>)obj::add);
        return results;
    }
    
    @Override
    public void visitColumnReferences(final Consumer<ColumnReference> columnReferenceConsumer) {
        for (final Expression expression : this.sqlTuple.getExpressions()) {
            if (!(expression instanceof ColumnReference)) {
                throw new IllegalArgumentException("Expecting ColumnReference, found : " + expression);
            }
            columnReferenceConsumer.accept((ColumnReference)expression);
        }
    }
}
