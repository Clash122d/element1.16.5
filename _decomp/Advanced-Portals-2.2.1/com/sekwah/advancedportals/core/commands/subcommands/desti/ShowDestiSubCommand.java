// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.desti;

import com.sekwah.advancedportals.core.util.Matrix;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import java.util.Iterator;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import java.awt.Color;
import java.util.Objects;
import com.sekwah.advancedportals.core.destination.Destination;
import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.serializeddata.Vector;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.util.GameScheduler;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PlayerDataServices;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class ShowDestiSubCommand implements SubCommand, SubCommandOnInit
{
    @Inject
    PlayerDataServices tempDataServices;
    @Inject
    GameScheduler gameScheduler;
    @Inject
    AdvancedPortalsCore core;
    @Inject
    DestinationServices destinationServices;
    @Inject
    ServerContainer serverContainer;
    @Inject
    ConfigRepository config;
    Vector BASE;
    Vector TIP;
    Vector LEFT;
    Vector RIGHT;
    
    public ShowDestiSubCommand() {
        this.BASE = new Vector(0.0, 0.0, -1.0);
        this.TIP = new Vector(0.0, 0.0, 1.0);
        this.LEFT = new Vector(0.7, 0.0, 0.2);
        this.RIGHT = new Vector(-0.7, 0.0, 0.2);
    }
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (this.core.getMcVersion()[1] < 16) {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.portal.show.unsupported"));
            return;
        }
        final PlayerData tempData = this.tempDataServices.getPlayerData(sender.getPlayerContainer());
        if (tempData.isDestiVisible()) {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.destination.show.disabled"));
        }
        else {
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("command.destination.show.enabled"));
        }
        tempData.setDestiVisible(!tempData.isDestiVisible());
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.SHOW_DESTI.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.destination.show.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.destination.show.detailedhelp");
    }
    
    @Override
    public void registered() {
        this.gameScheduler.intervalTickEvent("show_portal", () -> {
            this.serverContainer.getPlayers();
            final PlayerContainer[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final PlayerContainer player = array[i];
                final PlayerData tempData = this.tempDataServices.getPlayerData(player);
                if (!(!tempData.isDestiVisible())) {
                    this.destinationServices.getDestinations().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Destination destination = iterator.next();
                        final PlayerLocation pos = destination.getLoc();
                        if (Objects.equals(pos.getWorldName(), player.getWorldName()) && pos.distanceTo(player.getLoc()) < this.config.getShowVisibleRange()) {
                            this.drawArrow(player, pos, new Color(255, 221, 0));
                        }
                    }
                }
            }
        }, 1, 5);
    }
    
    public void drawArrow(final PlayerContainer player, final PlayerLocation playerLocation, final Color color) {
        final Matrix rotation = Matrix.identity().rotY(-playerLocation.getYaw()).rotX(playerLocation.getPitch());
        final Vector location = playerLocation.add(new Vector(0.0, 1.5, 0.0));
        final Vector base = rotation.transform(this.BASE).add(location);
        final Vector tip = rotation.transform(this.TIP).add(location);
        final Vector left = rotation.transform(this.LEFT).add(location);
        final Vector right = rotation.transform(this.RIGHT).add(location);
        player.drawLine(base, tip, color, 0.25f);
        player.drawLine(tip, left, color, 0.25f);
        player.drawLine(tip, right, color, 0.25f);
    }
}
