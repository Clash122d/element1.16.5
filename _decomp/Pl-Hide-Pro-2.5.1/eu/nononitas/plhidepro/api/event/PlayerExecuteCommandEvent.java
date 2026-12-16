// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.event;

import eu.nononitas.plhidepro.api.player.PlHidePlayer;

public class PlayerExecuteCommandEvent extends Event
{
    private final PlHidePlayer plHidePlayer;
    private final String command;
    private boolean isBlocked;
    private String blockedMessage;
    
    public PlayerExecuteCommandEvent(final PlHidePlayer plHidePlayer, final String command, final boolean isBlocked, final String blockedMessage) {
        this.plHidePlayer = plHidePlayer;
        this.command = command;
        this.isBlocked = isBlocked;
        this.blockedMessage = blockedMessage;
    }
    
    public void setBlocked(final boolean isBlocked) {
        this.isBlocked = isBlocked;
    }
    
    public void setBlockedMessage(final String blockedMessage) {
        this.blockedMessage = blockedMessage;
    }
    
    public PlHidePlayer getPlHidePlayer() {
        return this.plHidePlayer;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public boolean isBlocked() {
        return this.isBlocked;
    }
    
    public String getBlockedMessage() {
        return this.blockedMessage;
    }
}
