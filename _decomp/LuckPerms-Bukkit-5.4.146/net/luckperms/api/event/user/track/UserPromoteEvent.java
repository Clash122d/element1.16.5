// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.user.track;

public interface UserPromoteEvent extends UserTrackEvent
{
    default TrackAction getAction() {
        return TrackAction.PROMOTION;
    }
}
