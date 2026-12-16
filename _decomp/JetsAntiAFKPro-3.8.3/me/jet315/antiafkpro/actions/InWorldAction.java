// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.jet315.antiafkpro.manager.AFKPlayer;

public class InWorldAction extends Action
{
    private String worldName;
    
    public InWorldAction(final ActionType actionType, final String worldName) {
        super(actionType, worldName);
        this.worldName = worldName;
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        return afkPlayer.getPlayer().getWorld().getName().equalsIgnoreCase(this.worldName);
    }
}
