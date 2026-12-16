// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class PostgreSQLArrayTrimEmulation extends AbstractArrayTrimFunction
{
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final SqlAstNode arrayExpression = (SqlAstNode)sqlAstArguments.get(0);
        final SqlAstNode elementCountExpression = (SqlAstNode)sqlAstArguments.get(1);
        sqlAppender.append("coalesce((select array_agg(t.val order by t.idx) from unnest(");
        arrayExpression.accept(walker);
        sqlAppender.append(") with ordinality t(val,idx) where t.idx<=cardinality(");
        arrayExpression.accept(walker);
        sqlAppender.append(")-");
        elementCountExpression.accept(walker);
        String arrayTypeName = null;
        if (returnType != null) {
            final DomainType<?> type = returnType.getSqmType();
            if (type instanceof BasicPluralType) {
                final BasicPluralType<?, ?> pluralType = (BasicPluralType)type;
                if (needsArrayCasting(pluralType.getElementType())) {
                    arrayTypeName = DdlTypeHelper.getCastTypeName(returnType, walker.getSessionFactory().getTypeConfiguration());
                }
            }
        }
        if (arrayTypeName != null) {
            sqlAppender.append("),cast(array[] as ");
            sqlAppender.appendSql(arrayTypeName);
            sqlAppender.appendSql("))");
        }
        else {
            sqlAppender.append("),array[])");
        }
    }
    
    private static boolean needsArrayCasting(final BasicType<?> elementType) {
        return elementType.getJdbcType().isString();
    }
}
