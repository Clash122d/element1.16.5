// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Map;

@FunctionalInterface
public interface JdbcParameterBySqmParameterAccess
{
    Map<SqmParameter<?>, List<List<JdbcParameter>>> getJdbcParamsBySqmParam();
}
