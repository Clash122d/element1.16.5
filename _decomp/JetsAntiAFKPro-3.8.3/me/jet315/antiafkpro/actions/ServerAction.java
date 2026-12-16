// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.jet315.antiafkpro.utils.BungeeChannels;
import me.jet315.antiafkpro.manager.AFKPlayer;

public class ServerAction extends Action
{
    public ServerAction(final ActionType actionType, final String s) {
        super(actionType, s);
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        return BungeeChannels.connectToServer(afkPlayer.getPlayer(), this.getActionArgument());
    }
}
