// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.container;

import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.command.CommandSender;
import com.sekwah.advancedportals.core.tags.CommandTag;
import org.bukkit.plugin.Plugin;
import com.sekwah.advancedportals.spigot.AdvancedPortalsPlugin;
import java.util.UUID;
import org.bukkit.entity.Player;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import org.bukkit.World;
import com.sekwah.advancedportals.core.connector.containers.WorldContainer;
import java.util.function.Function;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.List;
import org.bukkit.Server;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.CoreListeners;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;

public class SpigotServerContainer implements ServerContainer
{
    @Inject
    private CoreListeners coreListeners;
    private final Server server;
    private final List<String> commonTriggerBlockList;
    private final List<String> fullTriggerBlockList;
    
    public SpigotServerContainer(final Server server) {
        this.commonTriggerBlockList = Arrays.asList(Material.WATER, Material.LAVA, Material.AIR, Material.NETHER_PORTAL, Material.END_GATEWAY, Material.END_PORTAL).stream().map((Function<? super Object, ? extends String>)Enum::name).toList();
        this.fullTriggerBlockList = Arrays.stream(Material.values()).map((Function<? super Material, ? extends String>)Enum::name).toList();
        this.server = server;
    }
    
    @Override
    public WorldContainer getWorld(final String name) {
        final World world = this.server.getWorld(name);
        if (world != null) {
            return new SpigotWorldContainer(world);
        }
        return null;
    }
    
    @Override
    public PlayerContainer getPlayer(final String name) {
        final Player player = this.server.getPlayer(name);
        if (player != null) {
            return new SpigotPlayerContainer(player);
        }
        return null;
    }
    
    @Override
    public PlayerContainer getPlayer(final UUID name) {
        final Player player = this.server.getPlayer(name);
        if (player != null) {
            return new SpigotPlayerContainer(player);
        }
        return null;
    }
    
    @Override
    public List<String> getAllTriggerBlocks() {
        return this.fullTriggerBlockList;
    }
    
    @Override
    public List<String> getCommonTriggerBlocks() {
        return this.commonTriggerBlockList;
    }
    
    @Override
    public PlayerContainer[] getPlayers() {
        return (PlayerContainer[])this.server.getOnlinePlayers().stream().map(SpigotPlayerContainer::new).toArray(PlayerContainer[]::new);
    }
    
    @Override
    public void registerOutgoingChannel(final String channel) {
        this.server.getMessenger().registerOutgoingPluginChannel((Plugin)AdvancedPortalsPlugin.getInstance(), channel);
    }
    
    @Override
    public void registerIncomingChannel(final String channel) {
        this.server.getMessenger().registerIncomingPluginChannel((Plugin)AdvancedPortalsPlugin.getInstance(), channel, (s, player, bytes) -> this.coreListeners.incomingMessage(new SpigotPlayerContainer(player), s, bytes));
    }
    
    @Override
    public void dispatchCommand(final UUID uuid, final String command, final CommandTag.CommandLevel commandLevel) {
        final Player player = this.server.getPlayer(uuid);
        switch (commandLevel) {
            case CONSOLE: {
                this.server.dispatchCommand((CommandSender)this.server.getConsoleSender(), command);
                break;
            }
            case PLAYER: {
                this.server.dispatchCommand((CommandSender)player, command);
                break;
            }
            case OP:
            case PERMISSION_WILDCARD: {
                this.executeCommandWithPermission(player, this.server, command, commandLevel);
                break;
            }
        }
    }
    
    private void executeCommandWithPermission(final Player player, final Server server, final String command, final CommandTag.CommandLevel commandLevel) {
        switch (commandLevel) {
            case PERMISSION_WILDCARD: {
                if (player.hasPermission("*")) {
                    server.dispatchCommand((CommandSender)player, command);
                    return;
                }
                final PermissionAttachment permissionAttachment = player.addAttachment(server.getPluginManager().getPlugin("AdvancedPortals"));
                try {
                    permissionAttachment.setPermission("*", true);
                    server.dispatchCommand((CommandSender)player, command);
                }
                finally {
                    player.removeAttachment(permissionAttachment);
                }
                break;
            }
            case OP: {
                if (player.isOp()) {
                    server.dispatchCommand((CommandSender)player, command);
                    return;
                }
                try {
                    player.setOp(true);
                    server.dispatchCommand((CommandSender)player, command);
                }
                finally {
                    player.setOp(false);
                }
                break;
            }
        }
    }
    
    @Override
    public String matchMaterialName(final String materialName) {
        return Arrays.stream(Material.values()).map((Function<? super Material, ? extends String>)Enum::name).filter(name -> name.equalsIgnoreCase(materialName)).findFirst().orElse(null);
    }
}
