// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import java.io.Serializable;

@Deprecated(since = "6.0")
public interface Instantiator extends Serializable
{
    Object instantiate(final Object p0);
    
    Object instantiate();
    
    boolean isInstance(final Object p0);
}
