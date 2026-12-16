// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class OracleArrayConstructorFunction extends ArrayConstructorFunction
{
    public OracleArrayConstructorFunction(final boolean list) {
        super(list, false);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        if (returnType == null) {
            throw new SemanticException("Oracle array constructor emulation requires knowledge about the return type, but resolved return type could not be determined");
        }
        final DomainType<?> type = returnType.getSqmType();
        if (!(type instanceof BasicPluralType)) {
            throw new SemanticException("Oracle array constructor emulation requires a basic plural return type, but resolved return type was: " + type);
        }
        final BasicPluralType<?, ?> pluralType = (BasicPluralType)type;
        final String arrayTypeName = DdlTypeHelper.getCastTypeName(pluralType, walker.getSessionFactory().getTypeConfiguration());
        sqlAppender.appendSql(arrayTypeName);
        final int size = sqlAstArguments.size();
        if (size == 0) {
            sqlAppender.append('(');
        }
        else {
            char separator = '(';
            for (int i = 0; i < size; ++i) {
                final SqlAstNode argument = (SqlAstNode)sqlAstArguments.get(i);
                sqlAppender.append(separator);
                argument.accept(walker);
                separator = ',';
            }
        }
        sqlAppender.append(')');
    }
}
