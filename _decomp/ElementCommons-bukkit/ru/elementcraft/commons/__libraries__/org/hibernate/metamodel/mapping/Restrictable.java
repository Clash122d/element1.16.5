// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;

public interface Restrictable extends FilterRestrictable, WhereRestrictable
{
    @Deprecated(forRemoval = true)
    default void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.applyBaseRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, false, treatAsDeclarations, creationState);
    }
    
    void applyBaseRestrictions(final Consumer<Predicate> p0, final TableGroup p1, final boolean p2, final Map<String, Filter> p3, final boolean p4, final Set<String> p5, final SqlAstCreationState p6);
}
