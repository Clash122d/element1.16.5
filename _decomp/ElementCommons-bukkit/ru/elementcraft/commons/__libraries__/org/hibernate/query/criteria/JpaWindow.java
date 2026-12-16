// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaWindow
{
    JpaWindow partitionBy(final Expression<?>... p0);
    
    JpaWindow orderBy(final Order... p0);
    
    JpaWindow frameRows(final JpaWindowFrame p0, final JpaWindowFrame p1);
    
    JpaWindow frameRange(final JpaWindowFrame p0, final JpaWindowFrame p1);
    
    JpaWindow frameGroups(final JpaWindowFrame p0, final JpaWindowFrame p1);
    
    JpaWindow frameExclude(final FrameExclusion p0);
}
