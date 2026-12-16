// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.track.mutate;

import net.luckperms.api.event.util.Param;

public interface TrackRemoveGroupEvent extends TrackMutateEvent
{
    @Param(3)
    String getGroup();
}
