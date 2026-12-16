// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.track;

import net.luckperms.api.event.util.Param;
import net.luckperms.api.track.Track;
import net.luckperms.api.event.LuckPermsEvent;

public interface TrackLoadEvent extends LuckPermsEvent
{
    @Param(0)
    Track getTrack();
}
