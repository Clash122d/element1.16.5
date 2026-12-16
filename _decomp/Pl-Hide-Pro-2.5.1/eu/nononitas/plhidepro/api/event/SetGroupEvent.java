// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.event;

import eu.nononitas.plhidepro.api.group.Group;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;

public final class SetGroupEvent extends Event
{
    private final PlHidePlayer plHidePlayer;
    private Group group;
    
    public SetGroupEvent(final PlHidePlayer plHidePlayer, final Group group) {
        this.plHidePlayer = plHidePlayer;
        this.group = group;
    }
    
    public void setGroup(final Group group) {
        this.group = group;
    }
    
    public PlHidePlayer getPlHidePlayer() {
        return this.plHidePlayer;
    }
    
    public Group getGroup() {
        return this.group;
    }
}
