// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class ArrayContainsUnnestFunction extends AbstractArrayContainsFunction
{
    public ArrayContainsUnnestFunction(final boolean nullable, final TypeConfiguration typeConfiguration) {
        super(nullable, typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression haystackExpression = (Expression)sqlAstArguments.get(0);
        final Expression needleExpression = (Expression)sqlAstArguments.get(1);
        final JdbcMappingContainer needleTypeContainer = needleExpression.getExpressionType();
        final JdbcMapping needleType = (needleTypeContainer == null) ? null : needleTypeContainer.getSingleJdbcMapping();
        if (needleType == null || needleType instanceof BasicPluralType) {
            ArrayContainsUnnestFunction.LOG.deprecatedArrayContainsWithArray();
            sqlAppender.append('(');
            if (ArrayHelper.isNullable(haystackExpression)) {
                walker.render(haystackExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
                sqlAppender.append(" is not null and ");
            }
            if (ArrayHelper.isNullable(needleExpression)) {
                walker.render(needleExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
                sqlAppender.append(" is not null and ");
            }
            if (!this.nullable) {
                sqlAppender.append("not exists(select 1 from unnest(");
                walker.render(needleExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
                sqlAppender.append(") t(i) where t.i is null) and ");
            }
            sqlAppender.append("not exists(select * from unnest(");
            walker.render(needleExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
            sqlAppender.append(") except select * from unnest(");
            walker.render(haystackExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
            sqlAppender.append(")))");
        }
        else {
            sqlAppender.append("exists(select 1 from unnest(");
            walker.render(haystackExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
            sqlAppender.append(") t(i) where t.i");
            if (this.nullable) {
                sqlAppender.append(" is not distinct from ");
            }
            else {
                sqlAppender.append('=');
            }
            walker.render(needleExpression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
            sqlAppender.append(")");
        }
    }
}
