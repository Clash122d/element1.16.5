// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api;

import eu.nononitas.plhidepro.api.event.EventManager;
import eu.nononitas.plhidepro.api.player.PlayerManager;

public final class PlHideAPI
{
    private static final PlayerManager playerManager;
    private static final EventManager eventManager;
    
    public static EventManager getEventManager() {
        return PlHideAPI.eventManager;
    }
    
    public static PlayerManager getPlayerManager() {
        return PlHideAPI.playerManager;
    }
    
    static {
        eventManager = new EventManager();
        PlayerManager playerManager2;
        try {
            playerManager2 = (PlayerManager)Class.forName("eu.nononitas.plhidepro.a.a").newInstance();
        }
        catch (final InstantiationException | IllegalAccessException | ClassNotFoundException ex) {
            ((Throwable)ex).printStackTrace();
            playerManager2 = null;
        }
        playerManager = playerManager2;
    }
}
