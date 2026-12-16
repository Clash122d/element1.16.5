// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class HSQLArrayFillFunction extends AbstractArrayFillFunction
{
    public HSQLArrayFillFunction(final boolean list) {
        super(list);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.append("coalesce(case when ");
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        sqlAppender.append("<>0 then (select array_agg(");
        walker.render((SqlAstNode)sqlAstArguments.get(0), SqlAstNodeRenderingMode.NO_UNTYPED);
        sqlAppender.append(") from unnest(sequence_array(1,");
        ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
        sqlAppender.append(",1))) end,array[])");
    }
}
