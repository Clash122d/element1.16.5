// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaManipulationCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;

public interface SqmDmlStatement<E> extends SqmStatement<E>, SqmCteContainer, JpaManipulationCriteria<E>
{
    SqmRoot<E> getTarget();
    
    void setTarget(final JpaRoot<E> p0);
}
