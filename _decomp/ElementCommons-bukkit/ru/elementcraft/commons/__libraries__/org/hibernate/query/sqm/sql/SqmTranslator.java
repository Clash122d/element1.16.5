// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.JdbcParameterBySqmParameterAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public interface SqmTranslator<T extends Statement> extends SqmToSqlAstConverter, FromClauseAccess, JdbcParameterBySqmParameterAccess
{
    SqmTranslation<T> translate();
}
