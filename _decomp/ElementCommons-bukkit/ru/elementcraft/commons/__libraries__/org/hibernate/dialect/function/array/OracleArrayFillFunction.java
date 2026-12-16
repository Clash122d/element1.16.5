// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class OracleArrayFillFunction extends AbstractArrayFillFunction
{
    public OracleArrayFillFunction(final boolean list) {
        super(list);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final String arrayTypeName = DdlTypeHelper.getTypeName(returnType, walker.getSessionFactory().getTypeConfiguration());
        sqlAppender.append(arrayTypeName);
        sqlAppender.append("_fill(");
        ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
        sqlAppender.append(',');
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        sqlAppender.append(')');
    }
}
