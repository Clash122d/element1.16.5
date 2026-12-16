// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;

@FunctionalInterface
public interface TableInclusionChecker
{
    boolean include(final TableMapping p0);
}
