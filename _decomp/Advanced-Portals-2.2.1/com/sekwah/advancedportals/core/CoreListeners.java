// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core;

import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import com.sekwah.advancedportals.core.connector.containers.EntityContainer;
import com.sekwah.advancedportals.core.data.BlockAxis;
import java.util.Objects;
import com.sekwah.advancedportals.core.connector.containers.WorldContainer;
import com.sekwah.advancedportals.core.data.Direction;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import com.sekwah.advancedportals.core.warphandler.TriggerType;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataInput;
import com.sekwah.advancedportals.core.network.ServerDestiPacket;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.util.GameScheduler;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PlayerDataServices;

public class CoreListeners
{
    @Inject
    private PlayerDataServices playerDataServices;
    @Inject
    private PortalServices portalServices;
    @Inject
    private DestinationServices destinationServices;
    @Inject
    private ConfigRepository configRepository;
    @Inject
    private GameScheduler gameScheduler;
    
    public void playerJoin(final PlayerContainer player) {
        this.playerDataServices.setJoinCooldown(player);
        this.setIfInPortal(player);
    }
    
    private void setIfInPortal(final PlayerContainer player) {
        String inPortal = this.portalServices.inPortalRegionGetName(player.getBlockLoc());
        if (inPortal == null) {
            inPortal = this.portalServices.inPortalRegionGetName(player.getBlockLoc().addY((int)player.getHeight()));
        }
        this.playerDataServices.getPlayerData(player).setInPortal(inPortal);
    }
    
    public void teleportEvent(final PlayerContainer player) {
        this.playerDataServices.setJoinCooldown(player);
    }
    
    public void playerLeave(final PlayerContainer player) {
        this.playerDataServices.playerLeave(player);
    }
    
    public void incomingMessage(final PlayerContainer player, final String channel, final byte[] message) {
        final ByteArrayDataInput buffer = ByteStreams.newDataInput(message);
        final String utf;
        final String messageType = utf = buffer.readUTF();
        switch (utf) {
            case "server:destination": {
                final ServerDestiPacket serverDestiPacket = ServerDestiPacket.decode(buffer);
                this.destinationServices.teleportToDestination(serverDestiPacket.getDestination(), player, true);
                break;
            }
        }
    }
    
    public void tick() {
        this.gameScheduler.tick();
    }
    
    public void playerMove(final PlayerContainer player, final PlayerLocation toLoc) {
        this.portalServices.checkPortalActivation(player, toLoc, TriggerType.MOVEMENT);
    }
    
    public boolean blockBreak(final PlayerContainer player, final BlockLocation blockPos, final String blockMaterial, final String itemInHandMaterial, final String itemInHandName) {
        if (!this.configRepository.getPortalProtection()) {
            return true;
        }
        if (player == null) {
            return !this.portalServices.inPortalRegionProtected(blockPos);
        }
        if (!Permissions.BUILD.hasPermission(player) && this.portalServices.inPortalRegionProtected(blockPos)) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.nobuild"));
            return false;
        }
        return true;
    }
    
    public boolean blockPlace(final PlayerContainer player, final BlockLocation blockPos, final String blockMaterial, final String itemInHandMaterial, final String itemInHandName) {
        if (player != null && Permissions.BUILD.hasPermission(player)) {
            final WorldContainer world = player.getWorld();
            if (itemInHandName.equals("§5Portal Block Placer")) {
                world.setBlock(blockPos, "NETHER_PORTAL");
                for (final Direction direction : Direction.values()) {
                    final BlockLocation checkLoc = new BlockLocation(blockPos, direction);
                    if (world.getBlock(checkLoc).equals("NETHER_PORTAL")) {
                        world.setBlockAxis(blockPos, world.getBlockAxis(checkLoc));
                        break;
                    }
                }
                return true;
            }
            if (itemInHandName.equals("§8End Portal Block Placer")) {
                world.setBlock(blockPos, "END_PORTAL");
                return true;
            }
            if (itemInHandName.equals("§8Gateway Block Placer")) {
                world.setBlock(blockPos, "END_GATEWAY");
                world.disableBeacon(blockPos);
                return true;
            }
            return true;
        }
        else {
            if (this.portalServices.inPortalRegionProtected(blockPos)) {
                if (player != null) {
                    player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.nobuild"));
                }
                return false;
            }
            return true;
        }
    }
    
    public boolean blockInteract(final PlayerContainer player, final BlockLocation blockPos) {
        return true;
    }
    
    public boolean playerInteractWithBlock(final PlayerContainer player, final String blockMaterialname, final String itemMaterialName, final String itemName, final BlockLocation blockLoc, final boolean leftClick) {
        if (itemName != null && Permissions.CREATE_PORTAL.hasPermission(player) && itemMaterialName.equalsIgnoreCase(this.configRepository.getSelectorMaterial()) && (!this.configRepository.getUseOnlySpecialAxe() || itemName.equals("§ePortal Region Selector"))) {
            this.playerDataServices.playerSelectorActivate(player, blockLoc, leftClick);
            return false;
        }
        if (itemName == null || !leftClick || !Objects.equals(itemMaterialName, "PURPLE_WOOL") || !itemName.equals("§5Portal Block Placer") || !Permissions.BUILD.hasPermission(player)) {
            return true;
        }
        if (!Objects.equals(blockMaterialname, "NETHER_PORTAL")) {
            return false;
        }
        final WorldContainer world = player.getWorld();
        if (world.getBlockAxis(blockLoc) == BlockAxis.X) {
            world.setBlockAxis(blockLoc, BlockAxis.Z);
        }
        else {
            world.setBlockAxis(blockLoc, BlockAxis.X);
        }
        return false;
    }
    
    public void worldChange(final PlayerContainer player) {
        this.playerDataServices.setJoinCooldown(player);
        this.setIfInPortal(player);
    }
    
    public boolean preventEntityCombust(final EntityContainer entity) {
        return this.portalServices.inPortalRegion(entity.getBlockLoc(), 2);
    }
    
    public boolean entityPortalEvent(final EntityContainer entity) {
        final BlockLocation pos = entity.getBlockLoc();
        if (entity instanceof final PlayerContainer player) {
            final PlayerData playerData = this.playerDataServices.getPlayerData(player);
            if (playerData.getPortalBlockCooldown()) {
                return false;
            }
        }
        return !this.portalServices.inPortalRegion(pos, 1) && !this.portalServices.inPortalRegion(pos.addY((int)entity.getHeight()), 1);
    }
    
    public boolean playerPortalEvent(final PlayerContainer player, final PlayerLocation toLoc) {
        final PlayerData playerData = this.playerDataServices.getPlayerData(player);
        if (playerData.getPortalBlockCooldown()) {
            return false;
        }
        final PortalServices.PortalActivationResult portalResult = this.portalServices.checkPortalActivation(player, toLoc, TriggerType.PORTAL);
        if (portalResult != PortalServices.PortalActivationResult.NOT_IN_PORTAL) {
            return false;
        }
        final BlockLocation pos = player.getBlockLoc();
        final boolean feetInPortal = this.portalServices.inPortalRegion(pos, 1);
        final boolean headInPortal = this.portalServices.inPortalRegion(pos.addY((int)player.getHeight()), 1);
        return !feetInPortal && !headInPortal;
    }
    
    public boolean physicsEvent(final BlockLocation blockLocation, final String string) {
        return !this.configRepository.getDisablePhysicsEvents() || !this.portalServices.inPortalRegionProtected(blockLocation);
    }
}
