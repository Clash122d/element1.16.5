// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session;

import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Identifiable;

public interface SessionKey extends Identifiable
{
    @Nullable
    String getName();
    
    boolean isActive();
    
    boolean isPersistent();
}
