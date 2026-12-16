// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

public interface JpaManipulationCriteria<E> extends JpaQueryableCriteria<E>
{
    JpaRoot<E> getTarget();
    
    void setTarget(final JpaRoot<E> p0);
}
