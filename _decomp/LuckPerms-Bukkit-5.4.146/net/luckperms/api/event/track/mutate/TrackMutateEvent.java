// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.track.mutate;

import java.util.List;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.track.Track;
import net.luckperms.api.event.LuckPermsEvent;

public interface TrackMutateEvent extends LuckPermsEvent
{
    @Param(0)
    Track getTrack();
    
    @Param(1)
    List<String> getStateBefore();
    
    @Param(2)
    List<String> getStateAfter();
}
