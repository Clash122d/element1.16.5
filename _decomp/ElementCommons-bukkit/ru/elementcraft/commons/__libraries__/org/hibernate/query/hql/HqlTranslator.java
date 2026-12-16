// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface HqlTranslator
{
     <R> SqmStatement<R> translate(final String p0, final Class<R> p1);
}
