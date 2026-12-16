// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.network.ProxyCommandPacket;
import com.sekwah.advancedportals.core.serializeddata.config.CommandPortalConfig;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class CommandTag implements Tag.Activation, Tag.Split, Tag.Creation
{
    @Inject
    ConfigRepository configRepository;
    public static String TAG_NAME;
    private final Tag.TagType[] tagTypes;
    
    public CommandTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return CommandTag.TAG_NAME;
    }
    
    @Nullable
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.command.description");
    }
    
    @Nullable
    @Override
    public String splitString() {
        return ",";
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        final CommandPortalConfig commandPortals = this.configRepository.getCommandPortals();
        if (!commandPortals.enabled) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.disabled"));
            return false;
        }
        for (String command : argData) {
            final char executionCommand = command.charAt(0);
            switch (executionCommand) {
                case '!': {
                    if (!commandPortals.op) {
                        player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.op.disabled"));
                        return false;
                    }
                    break;
                }
                case '#': {
                    if (!commandPortals.console) {
                        player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.console.disabled"));
                        return false;
                    }
                    break;
                }
                case '^': {
                    if (!commandPortals.permsWildcard) {
                        player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.permswildcard.disabled"));
                        return false;
                    }
                    break;
                }
                case '%': {
                    if (!commandPortals.proxy || !this.configRepository.getEnableProxySupport()) {
                        player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.proxy.disabled"));
                        return false;
                    }
                    break;
                }
            }
        }
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        for (final String command : argData) {
            final char executionCommand = command.charAt(0);
            final String formattedCommand = command.replaceAll("@player", player.getName());
            switch (executionCommand) {
                case '!': {
                    player.getServer().dispatchCommand(player.getUUID(), formattedCommand.substring(1), CommandLevel.OP);
                    break;
                }
                case '#': {
                    player.getServer().dispatchCommand(player.getUUID(), formattedCommand.substring(1), CommandLevel.CONSOLE);
                    break;
                }
                case '^': {
                    player.getServer().dispatchCommand(player.getUUID(), formattedCommand.substring(1), CommandLevel.PERMISSION_WILDCARD);
                    break;
                }
                case '%': {
                    final ProxyCommandPacket packet = new ProxyCommandPacket(formattedCommand.substring(1));
                    player.sendPacket("advancedportals:message", packet.encode());
                    break;
                }
                default: {
                    player.getServer().dispatchCommand(player.getUUID(), formattedCommand, CommandLevel.PLAYER);
                    break;
                }
            }
        }
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        activationData.setWarpStatus(ActivationData.WarpedStatus.ACTIVATED);
        return true;
    }
    
    @Override
    public boolean created(final TagTarget target, final PlayerContainer player, final String[] argData) {
        if (argData != null) {
            final CommandPortalConfig commandPortals = this.configRepository.getCommandPortals();
            if (!commandPortals.enabled) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.disabled"));
                return false;
            }
            final int length = argData.length;
            final int n = 0;
            if (n < length) {
                final String command = argData[n];
                final char executionCommand = command.charAt(0);
                return switch (executionCommand) {
                    case '!' -> {
                        if (!commandPortals.op) {
                            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.op.disabled"));
                            yield false;
                        }
                        if (!Permissions.CREATE_COMMAND_OP.hasPermission(player)) {
                            player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("tag.command.nopermission", "OP"));
                            yield false;
                        }
                        yield true;
                    }
                    case '#' -> {
                        if (!commandPortals.console) {
                            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.console.disabled"));
                            yield false;
                        }
                        if (!Permissions.CREATE_COMMAND_CONSOLE.hasPermission(player)) {
                            player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("tag.command.nopermission", "Console"));
                            yield false;
                        }
                        yield true;
                    }
                    case '^' -> {
                        if (!commandPortals.permsWildcard) {
                            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.command.permswildcard.disabled"));
                            yield false;
                        }
                        if (!Permissions.CREATE_COMMAND_PERMS.hasPermission(player)) {
                            player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("tag.command.nopermission", "*"));
                            yield false;
                        }
                        yield true;
                    }
                    default -> true;
                };
            }
        }
        return false;
    }
    
    @Override
    public void destroyed(final TagTarget target, final PlayerContainer player, final String[] argData) {
    }
    
    static {
        CommandTag.TAG_NAME = "command";
    }
    
    public enum CommandLevel
    {
        OP, 
        PERMISSION_WILDCARD, 
        CONSOLE, 
        PLAYER;
    }
}
