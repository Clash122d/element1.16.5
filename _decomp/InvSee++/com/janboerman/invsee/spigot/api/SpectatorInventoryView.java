// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.template.Mirror;
import javax.annotation.Nullable;
import com.janboerman.invsee.spigot.api.logging.Difference;

public interface SpectatorInventoryView<Slot>
{
    SpectatorInventory<Slot> getTopInventory();
    
    @Nullable
    Difference getTrackedDifference();
    
    CreationOptions<Slot> getCreationOptions();
    
    String getTitle();
    
    Mirror<Slot> getMirror();
    
    Target getTarget();
}
