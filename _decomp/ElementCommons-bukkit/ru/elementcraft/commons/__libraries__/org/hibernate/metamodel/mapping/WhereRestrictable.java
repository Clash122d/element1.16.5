// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;

public interface WhereRestrictable
{
    boolean hasWhereRestrictions();
    
    void applyWhereRestrictions(final Consumer<Predicate> p0, final TableGroup p1, final boolean p2, final SqlAstCreationState p3);
}
