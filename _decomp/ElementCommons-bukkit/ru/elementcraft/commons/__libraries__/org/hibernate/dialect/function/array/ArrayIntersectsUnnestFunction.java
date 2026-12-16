// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class ArrayIntersectsUnnestFunction extends AbstractArrayIntersectsFunction
{
    public ArrayIntersectsUnnestFunction(final boolean nullable, final TypeConfiguration typeConfiguration) {
        super(nullable, typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression haystackExpression = (Expression)sqlAstArguments.get(0);
        final Expression needleExpression = (Expression)sqlAstArguments.get(1);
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
            sqlAppender.append("not exists(select 1 from unnest(");
            needleExpression.accept(walker);
            sqlAppender.append(") t(i) where t.i is null) and ");
        }
        sqlAppender.append("exists(select * from unnest(");
        needleExpression.accept(walker);
        sqlAppender.append(")");
        sqlAppender.append(" intersect ");
        sqlAppender.append("select * from unnest(");
        haystackExpression.accept(walker);
        sqlAppender.append(")))");
    }
}
