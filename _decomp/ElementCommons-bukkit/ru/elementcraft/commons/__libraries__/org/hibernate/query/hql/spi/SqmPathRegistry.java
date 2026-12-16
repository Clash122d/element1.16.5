// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmAliasedNode;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SqmPathRegistry
{
    void register(final SqmPath<?> p0);
    
    void registerByAliasOnly(final SqmFrom<?, ?> p0);
    
     <E> void replace(final SqmEntityJoin<E> p0, final SqmRoot<E> p1);
    
     <X extends SqmFrom<?, ?>> X findFromByAlias(final String p0, final boolean p1);
    
     <X extends SqmFrom<?, ?>> X findFromByPath(final NavigablePath p0);
    
     <X extends SqmFrom<?, ?>> X findFromExposing(final String p0);
    
     <X extends SqmFrom<?, ?>> X resolveFrom(final NavigablePath p0, final Function<NavigablePath, SqmFrom<?, ?>> p1);
    
     <X extends SqmFrom<?, ?>> X resolveFrom(final SqmPath<?> p0);
    
    void register(final SqmAliasedNode<?> p0);
    
    SqmAliasedNode<?> findAliasedNodeByAlias(final String p0);
    
    Integer findAliasedNodePosition(final String p0);
    
    SqmAliasedNode<?> findAliasedNodeByPosition(final int p0);
}
