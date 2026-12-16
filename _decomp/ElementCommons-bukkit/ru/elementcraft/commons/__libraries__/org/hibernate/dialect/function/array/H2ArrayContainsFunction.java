// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class H2ArrayContainsFunction extends AbstractArrayContainsFunction
{
    private final int maximumArraySize;
    
    public H2ArrayContainsFunction(final boolean nullable, final int maximumArraySize, final TypeConfiguration typeConfiguration) {
        super(nullable, typeConfiguration);
        this.maximumArraySize = maximumArraySize;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression haystackExpression = (Expression)sqlAstArguments.get(0);
        final Expression needleExpression = (Expression)sqlAstArguments.get(1);
        final JdbcMappingContainer needleTypeContainer = needleExpression.getExpressionType();
        final JdbcMapping needleType = (needleTypeContainer == null) ? null : needleTypeContainer.getSingleJdbcMapping();
        if (needleType == null || needleType instanceof BasicPluralType) {
            H2ArrayContainsFunction.LOG.deprecatedArrayContainsWithArray();
            sqlAppender.append('(');
            if (ArrayHelper.isNullable(haystackExpression)) {
                haystackExpression.accept(walker);
                sqlAppender.append(" is not null and ");
            }
            if (ArrayHelper.isNullable(needleExpression)) {
                needleExpression.accept(walker);
                sqlAppender.append(" is not null and ");
            }
            if (!this.nullable) {
                sqlAppender.append("not array_contains(");
                needleExpression.accept(walker);
                sqlAppender.append(",null) and ");
            }
            sqlAppender.append("not ");
            sqlAppender.append("exists(select array_get(");
            walker.render(needleExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
            sqlAppender.append(",t.i) from system_range(1,");
            sqlAppender.append(Integer.toString(this.maximumArraySize));
            sqlAppender.append(") t(i) where array_length(");
            needleExpression.accept(walker);
            sqlAppender.append(")>=t.i");
            sqlAppender.append(" except ");
            sqlAppender.append("select array_get(");
            haystackExpression.accept(walker);
            sqlAppender.append(",t.i) from system_range(1,");
            sqlAppender.append(Integer.toString(this.maximumArraySize));
            sqlAppender.append(") t(i) where array_length(");
            haystackExpression.accept(walker);
            sqlAppender.append(")>=t.i))");
        }
        else {
            sqlAppender.append("array_contains(");
            haystackExpression.accept(walker);
            sqlAppender.append(',');
            needleExpression.accept(walker);
            sqlAppender.append(')');
        }
    }
}
