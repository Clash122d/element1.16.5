// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.services;

import com.sekwah.advancedportals.core.warphandler.Tag;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.tags.NameTag;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import java.util.Collection;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import com.sekwah.advancedportals.core.connector.containers.WorldContainer;
import com.sekwah.advancedportals.core.util.PlayerUtils;
import java.util.Objects;
import com.sekwah.advancedportals.core.connector.containers.GameMode;
import com.sekwah.advancedportals.core.warphandler.TriggerType;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import com.sekwah.advancedportals.core.registry.TagRegistry;
import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import java.util.Map;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.IPortalRepository;
import com.sekwah.advancedportals.shadowed.inject.Singleton;

@Singleton
public class PortalServices
{
    @Inject
    private IPortalRepository portalRepository;
    @Inject
    private transient PlayerDataServices playerDataServices;
    @Inject
    private ConfigRepository configRepository;
    private final Map<String, AdvancedPortal> portalCache;
    @Inject
    TagRegistry tagRegistry;
    
    public PortalServices() {
        this.portalCache = new HashMap<String, AdvancedPortal>();
    }
    
    public void loadPortals() {
        final List<String> portalNames = this.portalRepository.getAllNames();
        this.portalCache.clear();
        for (final String name : portalNames) {
            final AdvancedPortal portal = this.portalRepository.get(name);
            if (portal == null) {
                continue;
            }
            this.portalCache.put(name, portal);
            portal.updateBounds(portal.getMinLoc(), portal.getMaxLoc());
        }
    }
    
    public boolean inPortalRegionProtected(final BlockLocation loc) {
        for (final AdvancedPortal portal : this.portalCache.values()) {
            if (portal.isLocationInPortal(loc, this.configRepository.getProtectionRadius())) {
                return true;
            }
        }
        return false;
    }
    
    public boolean inPortalRegionProtected(final PlayerLocation loc) {
        for (final AdvancedPortal portal : this.portalCache.values()) {
            if (portal.isLocationInPortal(loc, this.configRepository.getProtectionRadius())) {
                return true;
            }
        }
        return false;
    }
    
    public boolean inPortalRegion(final BlockLocation loc, final int extraBlocks) {
        return this.inPortalRegionGetName(loc, extraBlocks) != null;
    }
    
    public String inPortalRegionGetName(final PlayerLocation loc, final int extraBlocks) {
        return this.inPortalRegionGetName(loc.toBlockPos(), extraBlocks);
    }
    
    public String inPortalRegionGetName(final BlockLocation loc) {
        return this.inPortalRegionGetName(loc, 0);
    }
    
    public String inPortalRegionGetName(final BlockLocation loc, final int extraBlocks) {
        for (final AdvancedPortal portal : this.portalCache.values()) {
            if (portal.isLocationInPortal(loc, extraBlocks)) {
                return portal.getName();
            }
        }
        return null;
    }
    
    public AdvancedPortal getPortal(final String portalName) {
        return this.portalCache.get(portalName);
    }
    
    public PortalActivationResult checkPortalActivation(final PlayerContainer player, final PlayerLocation toLoc, final TriggerType triggerType) {
        if (this.configRepository.blockSpectatorMode() && player.getGameMode() == GameMode.SPECTATOR) {
            return PortalActivationResult.NOT_IN_PORTAL;
        }
        final BlockLocation blockLoc = toLoc.toBlockPos();
        final BlockLocation blockEntityTopLoc = blockLoc.addY(player.getHeight());
        final WorldContainer world = player.getWorld();
        final String blockMaterial = world.getBlock(blockLoc);
        final String blockEntityTopMaterial = world.getBlock(blockEntityTopLoc);
        final PlayerData playerData = this.playerDataServices.getPlayerData(player);
        for (final AdvancedPortal portal : this.portalCache.values()) {
            if ((portal.isLocationInPortal(toLoc) && portal.isTriggerBlock(blockMaterial)) || (portal.isLocationInPortal(blockEntityTopLoc) && portal.isTriggerBlock(blockEntityTopMaterial))) {
                final String portalName = portal.getName();
                if (Objects.equals(playerData.inPortal(), portalName)) {
                    return PortalActivationResult.PORTAL_DENIED;
                }
                switch (portal.activate(player, triggerType)) {
                    case SUCCESS: {
                        playerData.setInPortal(portal.getName());
                        return PortalActivationResult.PORTAL_ACTIVATED;
                    }
                    case FAILED_DO_KNOCKBACK: {
                        playerData.setInPortal(portal.getName());
                        final double strength = this.configRepository.getThrowbackStrength();
                        PlayerUtils.throwPlayerBack(player, strength);
                        return PortalActivationResult.PORTAL_DENIED;
                    }
                    default: {
                        continue;
                    }
                }
            }
        }
        if (playerData.inPortal() != null) {
            playerData.setNotInPortal();
        }
        return PortalActivationResult.NOT_IN_PORTAL;
    }
    
    public List<String> getPortalNames() {
        return this.portalRepository.getAllNames();
    }
    
    public List<AdvancedPortal> getPortals() {
        return new ArrayList<AdvancedPortal>(this.portalCache.values());
    }
    
    public boolean removePortal(final String name, final PlayerContainer player) {
        this.portalCache.remove(name);
        if (this.portalRepository.containsKey(name)) {
            this.portalRepository.delete(name);
            return true;
        }
        return false;
    }
    
    public AdvancedPortal createPortal(final PlayerContainer player, final ArrayList<DataTag> tags) {
        final PlayerData tempData = this.playerDataServices.getPlayerData(player);
        if (tempData.getPos1() == null || tempData.getPos2() == null) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.error.selection.missing"));
            return null;
        }
        if (!tempData.getPos1().getWorldName().equals(tempData.getPos2().getWorldName())) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.error.selection.differentworlds"));
            return null;
        }
        return this.createPortal(player, tempData.getPos1(), tempData.getPos2(), tags);
    }
    
    public AdvancedPortal createPortal(@Nullable final PlayerContainer player, final BlockLocation pos1, final BlockLocation pos2, final List<DataTag> tags) {
        final DataTag nameTag = tags.stream().filter(tag -> tag.NAME.equals(NameTag.TAG_NAME)).findFirst().orElse(null);
        final String name = (nameTag == null) ? null : nameTag.VALUES[0];
        if (nameTag == null || name == null || name.isEmpty()) {
            if (player != null) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.error.noname"));
            }
            return null;
        }
        if (this.portalRepository.containsKey(name)) {
            if (player != null) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("command.error.nametaken", name));
            }
            return null;
        }
        final AdvancedPortal portal = new AdvancedPortal(pos1, pos2, this.tagRegistry, this.playerDataServices);
        for (final DataTag portalTag : tags) {
            portal.setArgValues(portalTag);
        }
        for (final DataTag portalTag : tags) {
            final Tag.Creation creation = this.tagRegistry.getCreationHandler(portalTag.NAME);
            if (creation != null && !creation.created(portal, player, portalTag.VALUES)) {
                return null;
            }
        }
        try {
            if (!this.portalRepository.save(name, portal)) {
                return null;
            }
            this.portalCache.put(name, portal);
        }
        catch (final Exception e) {
            e.printStackTrace();
            if (player != null) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.error.save"));
            }
        }
        return portal;
    }
    
    public boolean removePlayerSelection(final PlayerContainer player) {
        return false;
    }
    
    public enum PortalActivationResult
    {
        NOT_IN_PORTAL, 
        PORTAL_TELEPORTED, 
        PORTAL_ACTIVATED, 
        PORTAL_DENIED;
    }
}
