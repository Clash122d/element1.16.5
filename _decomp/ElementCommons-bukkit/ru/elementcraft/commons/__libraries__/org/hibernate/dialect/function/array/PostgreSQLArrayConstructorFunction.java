// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class PostgreSQLArrayConstructorFunction extends ArrayConstructorFunction
{
    public PostgreSQLArrayConstructorFunction(final boolean list) {
        super(list, true);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        String arrayTypeName = null;
        if (returnType != null) {
            final DomainType<?> type = returnType.getSqmType();
            if (type instanceof BasicPluralType) {
                final BasicPluralType<?, ?> pluralType = (BasicPluralType)type;
                if (needsArrayCasting(pluralType.getElementType())) {
                    arrayTypeName = DdlTypeHelper.getCastTypeName(returnType, walker.getSessionFactory().getTypeConfiguration());
                    sqlAppender.append("cast(");
                }
            }
        }
        super.render(sqlAppender, sqlAstArguments, returnType, walker);
        if (arrayTypeName != null) {
            sqlAppender.appendSql(" as ");
            sqlAppender.appendSql(arrayTypeName);
            sqlAppender.appendSql(')');
        }
    }
    
    private static boolean needsArrayCasting(final BasicType<?> elementType) {
        return elementType.getJdbcType().isString();
    }
}
