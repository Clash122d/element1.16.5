// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class DB2FormatEmulation extends FormatFunction
{
    public DB2FormatEmulation(final TypeConfiguration typeConfiguration) {
        super("varchar_format", false, false, typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression datetime = (Expression)arguments.get(0);
        sqlAppender.appendSql("varchar_format(");
        if (TypeConfiguration.getSqlTemporalType(datetime.getExpressionType()) == TemporalType.TIME) {
            sqlAppender.appendSql("timestamp(current_date,");
            datetime.accept(walker);
            sqlAppender.appendSql(")");
        }
        else {
            datetime.accept(walker);
        }
        sqlAppender.appendSql(",");
        ((SqlAstNode)arguments.get(1)).accept(walker);
        sqlAppender.appendSql(")");
    }
}
