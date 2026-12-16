// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.commands;

import lombok.Generated;
import java.util.Iterator;
import eu.decentsoftware.holograms.api.Lang;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public final class CommandValidator
{
    public static Player getPlayer(final CommandSender sender) {
        if (!(sender instanceof Player)) {
            Lang.ONLY_PLAYER.send(sender);
            return null;
        }
        return (Player)sender;
    }
    
    public static boolean isIdentifier(final String identifier, final CommandBase commandBase) {
        if (identifier.equalsIgnoreCase(commandBase.getName())) {
            return true;
        }
        for (final String alias : commandBase.getAliases()) {
            if (identifier.equalsIgnoreCase(alias)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean canExecute(final CommandSender sender, final CommandBase commandBase) {
        if (commandBase.isPlayerOnly() && !(sender instanceof Player)) {
            Lang.ONLY_PLAYER.send(sender);
            return false;
        }
        final String[] permissions = commandBase.getPermissions();
        if (permissions == null || permissions.length == 0) {
            return true;
        }
        if (sender.hasPermission("dh.admin")) {
            return true;
        }
        for (final String permission : permissions) {
            if (sender.hasPermission(permission)) {
                return true;
            }
        }
        Lang.NO_PERM.send(sender);
        return false;
    }
    
    public static int getInteger(final String string) {
        try {
            return Integer.parseInt(string);
        }
        catch (final NumberFormatException ex) {
            return -1;
        }
    }
    
    @Generated
    private CommandValidator() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
