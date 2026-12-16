// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import com.sekwah.advancedportals.core.connector.containers.WorldContainer;
import java.util.Iterator;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import java.util.Objects;
import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.serializeddata.Vector;
import java.awt.Color;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.util.GameScheduler;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PlayerDataServices;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class ShowPortalSubCommand implements SubCommand, SubCommandOnInit
{
    boolean alternate_show_trigger;
    @Inject
    PlayerDataServices playerDataServices;
    @Inject
    GameScheduler gameScheduler;
    @Inject
    AdvancedPortalsCore core;
    @Inject
    ServerContainer serverContainer;
    @Inject
    PortalServices portalServices;
    @Inject
    ConfigRepository config;
    final Color POS1_COLOR;
    final Color POS2_COLOR;
    final Color SELECTION_COLOR;
    final Color OUTLINE_COLOR;
    final Color TRIGGER_COLOR;
    final Vector OFFSET;
    
    public ShowPortalSubCommand() {
        this.alternate_show_trigger = true;
        this.POS1_COLOR = new Color(0, 255, 0);
        this.POS2_COLOR = new Color(255, 0, 0);
        this.SELECTION_COLOR = new Color(166, 166, 166, 255);
        this.OUTLINE_COLOR = new Color(0, 255, 0, 100);
        this.TRIGGER_COLOR = new Color(0, 0, 255, 100);
        this.OFFSET = new Vector(0.5, 0.5, 0.5);
    }
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (this.core.getMcVersion()[1] < 16) {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.portal.show.unsupported"));
            return;
        }
        final PlayerData tempData = this.playerDataServices.getPlayerData(sender.getPlayerContainer());
        if (tempData.isPortalVisible()) {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.portal.show.disabled"));
        }
        else {
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("command.portal.show.enabled"));
        }
        tempData.setPortalVisible(!tempData.isPortalVisible());
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.SHOW_PORTAL.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.portal.show.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.portal.show.detailedhelp");
    }
    
    @Override
    public void registered() {
        this.gameScheduler.intervalTickEvent("show_portal", () -> {
            this.alternate_show_trigger = !this.alternate_show_trigger;
            this.serverContainer.getPlayers();
            final PlayerContainer[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final PlayerContainer player = array[i];
                final PlayerData tempData = this.playerDataServices.getPlayerData(player);
                if (!(!tempData.isPortalVisible())) {
                    final BlockLocation pos1 = tempData.getPos1();
                    final BlockLocation pos2 = tempData.getPos2();
                    if (pos1 != null && pos2 != null && pos1.getWorldName().equals(player.getWorldName()) && pos2.getWorldName().equals(player.getWorldName())) {
                        final int widthX = Math.abs(pos1.getPosX() - pos2.getPosX());
                        final int widthY = Math.abs(pos1.getPosY() - pos2.getPosY());
                        final int widthZ = Math.abs(pos1.getPosZ() - pos2.getPosZ());
                        final int totalBlocks = widthX * widthY * widthZ;
                        if (totalBlocks <= this.config.maxPortalVisualisationSize()) {
                            this.debugVisuals(player, pos1, pos2, this.SELECTION_COLOR);
                        }
                    }
                    if (pos1 != null && pos1.getWorldName().equals(player.getWorldName())) {
                        this.drawBox(player, pos1, pos1, this.POS1_COLOR, 0.25f);
                    }
                    if (pos2 != null && pos2.getWorldName().equals(player.getWorldName())) {
                        this.drawBox(player, pos2, pos2, this.POS2_COLOR, 0.25f);
                    }
                    if (pos1 != null && pos2 != null && pos1.getWorldName().equals(player.getWorldName()) && pos2.getWorldName().equals(player.getWorldName()) && pos1.distanceTo(pos2) <= this.config.maxSelectionVisualisationSize()) {
                        this.drawBox(player, pos1, pos2, this.SELECTION_COLOR, 1.0f);
                    }
                    this.portalServices.getPortals().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final AdvancedPortal portal = iterator.next();
                        if (Objects.equals(portal.getMinLoc().getWorldName(), player.getWorldName()) && portal.isLocationInPortal(player.getLoc(), this.config.getShowVisibleRange())) {
                            this.debugVisuals(player, portal, this.OUTLINE_COLOR, this.TRIGGER_COLOR);
                        }
                    }
                }
            }
        }, 1, 5);
    }
    
    private void debugVisuals(final PlayerContainer player, final BlockLocation pos1, final BlockLocation pos2, final Color color) {
        this.debugVisuals(player, pos1, pos2, color, null, null);
    }
    
    private void debugVisuals(final PlayerContainer player, final AdvancedPortal portal, final Color color, final Color triggerColor) {
        this.debugVisuals(player, portal.getMinLoc(), portal.getMaxLoc(), color, triggerColor, portal);
    }
    
    private void drawBox(final PlayerContainer player, final BlockLocation pos1, final BlockLocation pos2, final Color color, final float particleDensity) {
        final int minX = Math.min(pos1.getPosX(), pos2.getPosX());
        final int minY = Math.min(pos1.getPosY(), pos2.getPosY());
        final int minZ = Math.min(pos1.getPosZ(), pos2.getPosZ());
        final int maxX = Math.max(pos1.getPosX(), pos2.getPosX()) + 1;
        final int maxY = Math.max(pos1.getPosY(), pos2.getPosY()) + 1;
        final int maxZ = Math.max(pos1.getPosZ(), pos2.getPosZ()) + 1;
        player.drawLine(new Vector(minX, maxY, maxZ), new Vector(maxX, maxY, maxZ), color, particleDensity);
        player.drawLine(new Vector(minX, minY, minZ), new Vector(maxX, minY, minZ), color, particleDensity);
        player.drawLine(new Vector(minX, minY, minZ), new Vector(minX, maxY, minZ), color, particleDensity);
        player.drawLine(new Vector(maxX, minY, maxZ), new Vector(maxX, maxY, maxZ), color, particleDensity);
        player.drawLine(new Vector(maxX, maxY, minZ), new Vector(maxX, maxY, maxZ), color, particleDensity);
        player.drawLine(new Vector(minX, minY, minZ), new Vector(minX, minY, maxZ), color, particleDensity);
        player.drawLine(new Vector(maxX, minY, minZ), new Vector(maxX, maxY, minZ), color, particleDensity);
        player.drawLine(new Vector(maxX, minY, minZ), new Vector(maxX, minY, maxZ), color, particleDensity);
        player.drawLine(new Vector(minX, maxY, minZ), new Vector(maxX, maxY, minZ), color, particleDensity);
        player.drawLine(new Vector(minX, maxY, minZ), new Vector(minX, maxY, maxZ), color, particleDensity);
        player.drawLine(new Vector(minX, minY, maxZ), new Vector(maxX, minY, maxZ), color, particleDensity);
        player.drawLine(new Vector(minX, minY, maxZ), new Vector(minX, maxY, maxZ), color, particleDensity);
    }
    
    private void debugVisuals(final PlayerContainer player, final BlockLocation pos1, final BlockLocation pos2, final Color color, final Color triggerColor, final AdvancedPortal portal) {
        final int minX = Math.min(pos1.getPosX(), pos2.getPosX());
        final int minY = Math.min(pos1.getPosY(), pos2.getPosY());
        final int minZ = Math.min(pos1.getPosZ(), pos2.getPosZ());
        final int maxX = Math.max(pos1.getPosX(), pos2.getPosX());
        final int maxY = Math.max(pos1.getPosY(), pos2.getPosY());
        final int maxZ = Math.max(pos1.getPosZ(), pos2.getPosZ());
        final int size = pos1.getSize(pos2);
        final WorldContainer world = player.getWorld();
        if (size <= this.config.maxPortalVisualisationSize()) {
            this.drawBox(player, pos1, pos2, color, 0.5f);
            for (int x = minX; x <= maxX; ++x) {
                for (int y = minY; y <= maxY; ++y) {
                    for (int z = minZ; z <= maxZ; ++z) {
                        final BlockLocation pos3 = new BlockLocation(pos1.getWorldName(), x, y, z);
                        final boolean isTrigger = portal != null && portal.isTriggerBlock(world.getBlock(pos3));
                        if (isTrigger && this.alternate_show_trigger) {
                            player.spawnColoredDust(pos3.toVector().add(this.OFFSET), 0.2, 0.2, 0.2, 1, triggerColor);
                        }
                    }
                }
            }
        }
    }
}
