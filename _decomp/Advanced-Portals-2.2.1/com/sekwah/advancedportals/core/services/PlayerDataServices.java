// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.services;

import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import java.util.HashMap;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.IPlayerDataRepository;
import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import java.util.UUID;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.inject.Singleton;

@Singleton
public final class PlayerDataServices
{
    private Map<UUID, PlayerData> tempDataMap;
    @Inject
    private IPlayerDataRepository tempDataRepository;
    @Inject
    private ConfigRepository configRepository;
    
    public PlayerDataServices() {
        this.tempDataMap = new HashMap<UUID, PlayerData>();
    }
    
    public PlayerData getPlayerData(final PlayerContainer player) {
        return this.tempDataMap.computeIfAbsent(player.getUUID(), uuid -> {
            PlayerData tempData = this.tempDataRepository.get(player.getUUID().toString());
            if (tempData == null) {
                tempData = new PlayerData();
            }
            return tempData;
        });
    }
    
    public void setJoinCooldown(final PlayerContainer player) {
        final PlayerData tempData = this.getPlayerData(player);
        tempData.setJoinCooldown(this.configRepository.getPortalCooldown() * 1000L);
    }
    
    public void playerLeave(final PlayerContainer player) {
        this.tempDataRepository.save(player.getUUID().toString(), this.getPlayerData(player));
        this.tempDataMap.remove(player.getUUID());
    }
    
    public void playerSelectorActivate(final PlayerContainer player, final BlockLocation blockLoc, final boolean leftClick) {
        final PlayerData tempData = this.getPlayerData(player);
        if (leftClick) {
            tempData.setPos1(blockLoc);
        }
        else {
            tempData.setPos2(blockLoc);
        }
        player.sendMessage(Lang.translateInsertVariables("portal.selector.poschange", leftClick ? "1" : "2", blockLoc.getPosX(), blockLoc.getPosY(), blockLoc.getPosZ()));
    }
}
