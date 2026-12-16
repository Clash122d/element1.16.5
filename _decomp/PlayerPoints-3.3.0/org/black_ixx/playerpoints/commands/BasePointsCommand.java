// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;

public abstract class BasePointsCommand extends BaseRoseCommand
{
    protected final PlayerPointsAPI api;
    protected final LocaleManager localeManager;
    
    public BasePointsCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
        this.api = playerPoints.getAPI();
        this.localeManager = playerPoints.getManager(LocaleManager.class);
    }
}
