// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class SQLServerFormatEmulation extends FormatFunction
{
    public SQLServerFormatEmulation(final TypeConfiguration typeConfiguration) {
        super("format", typeConfiguration);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression datetime = (Expression)arguments.get(0);
        sqlAppender.appendSql("format(");
        if (this.needsDateTimeCast(datetime)) {
            sqlAppender.appendSql("cast(");
            datetime.accept(walker);
            sqlAppender.appendSql(" as datetime)");
        }
        else {
            datetime.accept(walker);
        }
        sqlAppender.appendSql(',');
        ((SqlAstNode)arguments.get(1)).accept(walker);
        sqlAppender.appendSql(')');
    }
    
    private boolean needsDateTimeCast(final Expression datetime) {
        final boolean isTime = TypeConfiguration.getSqlTemporalType(datetime.getExpressionType()) == TemporalType.TIME;
        return isTime && datetime.getExpressionType().getSingleJdbcMapping().getJdbcType().getDefaultSqlTypeCode() != 2013;
    }
}
