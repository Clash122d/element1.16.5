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

public class OracleArrayToStringFunction extends ArrayToStringFunction
{
    public OracleArrayToStringFunction(final TypeConfiguration typeConfiguration) {
        super(typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final String arrayTypeName = DdlTypeHelper.getTypeName(((Expression)sqlAstArguments.get(0)).getExpressionType(), walker.getSessionFactory().getTypeConfiguration());
        sqlAppender.append(arrayTypeName);
        sqlAppender.append("_to_string(");
        ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
        sqlAppender.append(',');
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        if (sqlAstArguments.size() > 2) {
            sqlAppender.append(',');
            ((SqlAstNode)sqlAstArguments.get(2)).accept(walker);
        }
        else {
            sqlAppender.append(",null");
        }
        sqlAppender.append(')');
    }
}
