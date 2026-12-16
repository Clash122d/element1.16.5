// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface RootTableGroupProducer extends TableGroupProducer
{
    TableGroup createRootTableGroup(final boolean p0, final NavigablePath p1, final String p2, final SqlAliasBase p3, final Supplier<Consumer<Predicate>> p4, final SqlAstCreationState p5);
}
