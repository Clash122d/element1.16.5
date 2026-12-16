// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.track;

import net.luckperms.api.event.cause.DeletionCause;
import java.util.List;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.event.LuckPermsEvent;

public interface TrackDeleteEvent extends LuckPermsEvent
{
    @Param(0)
    String getTrackName();
    
    @Param(1)
    List<String> getExistingData();
    
    @Param(2)
    DeletionCause getCause();
}
