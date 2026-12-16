// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public interface Restriction
{
    void render(final StringBuilder p0, final RestrictionRenderingContext p1);
}
