// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class ArrayContainsOperatorFunction extends ArrayContainsUnnestFunction
{
    public ArrayContainsOperatorFunction(final boolean nullable, final TypeConfiguration typeConfiguration) {
        super(nullable, typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression haystackExpression = (Expression)sqlAstArguments.get(0);
        final Expression needleExpression = (Expression)sqlAstArguments.get(1);
        final JdbcMappingContainer needleTypeContainer = needleExpression.getExpressionType();
        final JdbcMapping needleType = (needleTypeContainer == null) ? null : needleTypeContainer.getSingleJdbcMapping();
        if (needleType == null || needleType instanceof BasicPluralType) {
            ArrayContainsOperatorFunction.LOG.deprecatedArrayContainsWithArray();
            if (this.nullable) {
                super.render(sqlAppender, sqlAstArguments, returnType, walker);
            }
            else {
                haystackExpression.accept(walker);
                sqlAppender.append("@>");
                needleExpression.accept(walker);
            }
        }
        else if (this.nullable) {
            sqlAppender.append("array_position(");
            haystackExpression.accept(walker);
            sqlAppender.append(',');
            needleExpression.accept(walker);
            sqlAppender.append(") is not null");
        }
        else {
            haystackExpression.accept(walker);
            sqlAppender.append("@>");
            if (needsArrayCasting(needleExpression)) {
                sqlAppender.append("cast(array[");
                needleExpression.accept(walker);
                sqlAppender.append("] as ");
                sqlAppender.append(DdlTypeHelper.getCastTypeName(haystackExpression.getExpressionType(), walker.getSessionFactory().getTypeConfiguration()));
                sqlAppender.append(')');
            }
            else {
                sqlAppender.append("array[");
                needleExpression.accept(walker);
                sqlAppender.append(']');
            }
        }
    }
    
    private static boolean needsArrayCasting(final Expression elementExpression) {
        return elementExpression.getExpressionType().getSingleJdbcMapping().getJdbcType().isString();
    }
}
