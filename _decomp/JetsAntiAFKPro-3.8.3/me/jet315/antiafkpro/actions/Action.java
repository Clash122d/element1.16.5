// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.clip.placeholderapi.PlaceholderAPI;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.manager.AFKPlayer;

public abstract class Action
{
    private ActionType actionType;
    private String actionArgument;
    
    public Action(final ActionType actionType, final String actionArgument) {
        this.actionType = actionType;
        this.actionArgument = actionArgument;
    }
    
    public abstract boolean execute(final AFKPlayer p0);
    
    public ActionType getActionType() {
        return this.actionType;
    }
    
    protected String getActionArgument() {
        return this.actionArgument;
    }
    
    protected String getActionArgument(final AFKPlayer afkPlayer) {
        if (Properties.usePlaceholders) {
            return PlaceholderAPI.setPlaceholders(afkPlayer.getPlayer(), this.getActionArgument()).replaceAll("%player%", "%PLAYER%");
        }
        return this.actionArgument;
    }
}
