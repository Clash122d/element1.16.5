// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryTransformer
{
    QuerySpec transform(final CteContainer p0, final QuerySpec p1, final SqmToSqlAstConverter p2);
}
