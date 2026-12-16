// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlInterpretationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class SqlColumn extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final String columnName;
    
    public SqlColumn(final String columnName, final BasicType<?> type) {
        super("column", StandardArgumentsValidators.min(1), StandardFunctionReturnTypeResolvers.invariant((type == null) ? JavaObjectType.INSTANCE : type), null);
        this.columnName = columnName;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final SqlAstNode sqlAstNode = (SqlAstNode)arguments.get(0);
        ColumnReference reference;
        if (sqlAstNode instanceof Assignable) {
            final Assignable assignable = (Assignable)sqlAstNode;
            reference = assignable.getColumnReferences().get(0);
        }
        else {
            if (!(sqlAstNode instanceof Expression)) {
                throw new HqlInterpretationException("path did not map to a column");
            }
            final Expression expression = (Expression)sqlAstNode;
            reference = expression.getColumnReference();
        }
        sqlAppender.appendSql(reference.getQualifier());
        sqlAppender.appendSql('.');
        sqlAppender.appendSql(this.columnName);
    }
}
