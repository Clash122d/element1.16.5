// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class PostgreSQLArrayConcatFunction extends ArrayConcatFunction
{
    public PostgreSQLArrayConcatFunction() {
        super("", "||", "");
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.append("case when ");
        String separator = "";
        for (final SqlAstNode node : sqlAstArguments) {
            sqlAppender.append(separator);
            node.accept(walker);
            sqlAppender.append(" is not null");
            separator = " and ";
        }
        sqlAppender.append(" then ");
        super.render(sqlAppender, sqlAstArguments, returnType, walker);
        sqlAppender.append(" end");
    }
}
