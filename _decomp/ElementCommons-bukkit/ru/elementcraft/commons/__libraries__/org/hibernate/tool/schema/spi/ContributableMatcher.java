// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;

@FunctionalInterface
public interface ContributableMatcher
{
    public static final ContributableMatcher ALL = contributed -> true;
    public static final ContributableMatcher NONE = contributed -> false;
    
    boolean matches(final ContributableDatabaseObject p0);
}
