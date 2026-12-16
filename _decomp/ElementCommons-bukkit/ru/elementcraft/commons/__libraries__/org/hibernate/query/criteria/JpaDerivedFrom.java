// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaDerivedFrom<T> extends JpaFrom<T, T>
{
    JpaSubQuery<T> getQueryPart();
}
