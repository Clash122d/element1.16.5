// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;

public interface TableGroupJoinProducer extends TableGroupProducer
{
    SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup p0);
    
    boolean isSimpleJoinPredicate(final Predicate p0);
    
    TableGroupJoin createTableGroupJoin(final NavigablePath p0, final TableGroup p1, final String p2, final SqlAliasBase p3, final SqlAstJoinType p4, final boolean p5, final boolean p6, final SqlAstCreationState p7);
    
    TableGroup createRootTableGroupJoin(final NavigablePath p0, final TableGroup p1, final String p2, final SqlAliasBase p3, final SqlAstJoinType p4, final boolean p5, final Consumer<Predicate> p6, final SqlAstCreationState p7);
    
    default SqlAstJoinType determineSqlJoinType(final TableGroup lhs, final SqlAstJoinType requestedJoinType, final boolean fetched) {
        if (requestedJoinType != null) {
            return requestedJoinType;
        }
        if (fetched) {
            return this.getDefaultSqlAstJoinType(lhs);
        }
        return SqlAstJoinType.INNER;
    }
}
