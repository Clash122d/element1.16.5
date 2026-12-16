// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import buscript.Buscript;
import com.onarandombox.MultiverseCore.utils.AnchorManager;
import com.onarandombox.MultiverseCore.destination.DestinationFactory;
import com.pneumaticraft.commandhandler.multiverse.CommandHandler;
import com.onarandombox.MultiverseCore.utils.MVPermissions;
import com.onarandombox.MultiverseCore.utils.SafeTTeleporter;
import com.onarandombox.MultiverseCore.utils.MVPlayerSession;
import org.bukkit.entity.Player;
import com.onarandombox.MultiverseCore.utils.MVEconomist;
import com.onarandombox.MultiverseCore.utils.VaultHandler;

public interface Core
{
    @Deprecated
    VaultHandler getVaultHandler();
    
    MVEconomist getEconomist();
    
    void loadConfigs();
    
    MultiverseMessaging getMessaging();
    
    MVPlayerSession getPlayerSession(final Player p0);
    
    @Deprecated
    SafeTTeleporter getTeleporter();
    
    MVPermissions getMVPerms();
    
    CommandHandler getCommandHandler();
    
    DestinationFactory getDestFactory();
    
    MVWorldManager getMVWorldManager();
    
    boolean saveMVConfigs();
    
    AnchorManager getAnchorManager();
    
    @Deprecated
    Boolean regenWorld(final String p0, final Boolean p1, final Boolean p2, final String p3);
    
    void decrementPluginCount();
    
    void incrementPluginCount();
    
    int getPluginCount();
    
    String getAuthors();
    
    BlockSafety getBlockSafety();
    
    void setBlockSafety(final BlockSafety p0);
    
    LocationManipulation getLocationManipulation();
    
    void setLocationManipulation(final LocationManipulation p0);
    
    com.onarandombox.MultiverseCore.api.SafeTTeleporter getSafeTTeleporter();
    
    void setSafeTTeleporter(final com.onarandombox.MultiverseCore.api.SafeTTeleporter p0);
    
    MultiverseCoreConfig getMVConfig();
    
    Buscript getScriptAPI();
}
