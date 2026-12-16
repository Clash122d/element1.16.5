// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.Serializable;

public interface CascadeStyle extends Serializable
{
    boolean doCascade(final CascadingAction p0);
    
    boolean reallyDoCascade(final CascadingAction p0);
    
    boolean hasOrphanDelete();
}
