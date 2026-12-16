// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaBase;

public interface SqmQuery<T> extends JpaCriteriaBase, SqmNode
{
    SqmQuery<T> copy(final SqmCopyContext p0);
}
