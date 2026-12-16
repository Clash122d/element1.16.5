// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;

public interface SqmCorrelation<O, T> extends SqmFrom<O, T>, SqmPathWrapper<T, T>
{
    SqmRoot<O> getCorrelatedRoot();
}
