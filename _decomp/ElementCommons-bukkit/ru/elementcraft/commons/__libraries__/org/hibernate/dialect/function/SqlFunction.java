// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class SqlFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public SqlFunction() {
        super("sql", StandardArgumentsValidators.min(1), StandardFunctionReturnTypeResolvers.invariant(JavaObjectType.INSTANCE), null);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final QueryLiteral<String> sqlFragmentLiteral = (QueryLiteral<String>)arguments.get(0);
        final String sqlFragment = sqlFragmentLiteral.getLiteralValue();
        if (arguments.size() != 1) {
            int index = 0;
            for (int i = 1; i < arguments.size(); ++i) {
                final SqlAstNode argument = (SqlAstNode)arguments.get(i);
                final int paramIndex = sqlFragment.indexOf(63, index);
                if (paramIndex == -1) {
                    throw new IllegalArgumentException("The SQL function passes an argument at index " + i + " but the fragment contains no placeholder for the argument: " + sqlFragment);
                }
                sqlAppender.append(sqlFragment, index, paramIndex);
                argument.accept(walker);
                index = paramIndex + 1;
            }
            sqlAppender.append(sqlFragment, index, sqlFragment.length());
        }
        else {
            sqlAppender.appendSql(sqlFragment);
        }
    }
    
    @Override
    public String getArgumentListSignature() {
        return "";
    }
}
