// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelectCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;

public interface SqmSelectQuery<T> extends SqmQuery<T>, JpaSelectCriteria<T>, SqmNode, SqmCteContainer
{
    SqmQuerySpec<T> getQuerySpec();
    
    SqmQueryPart<T> getQueryPart();
    
    SqmSelectQuery<T> distinct(final boolean p0);
    
    SqmSelectQuery<T> copy(final SqmCopyContext p0);
}
