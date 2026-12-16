// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.jet315.antiafkpro.manager.AFKPlayer;

public class BypassPermissionAction extends Action
{
    public BypassPermissionAction(final ActionType actionType, final String s) {
        super(actionType, s);
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        return !afkPlayer.getPlayer().hasPermission(this.getActionArgument());
    }
}
