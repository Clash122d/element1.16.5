// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import org.bukkit.ChatColor;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import ru.elementcraft.commons.__libraries__.litecommands.platform.SuggestionListener;
import ru.elementcraft.commons.__libraries__.litecommands.platform.ExecuteListener;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;

class SimpleBlockedCommand extends SimpleCommand
{
    private static final String NO_PERMISSION_BUKKIT_MESSAGE;
    private static final String PERMISSION_SEPARATOR = ";";
    private final CommandSection<CommandSender> commandSection;
    private final BukkitNoPermission noPermissionHandler;
    
    SimpleBlockedCommand(final CommandSection<CommandSender> commandSection, final ExecuteListener<CommandSender> executeListener, final SuggestionListener<CommandSender> suggestionListener, final BukkitNoPermission noPermissionHandler) {
        super(commandSection, executeListener, suggestionListener);
        this.commandSection = commandSection;
        this.noPermissionHandler = noPermissionHandler;
        this.initializePermissions();
    }
    
    private void initializePermissions() {
        final CommandMeta commandMeta = this.commandSection.meta();
        final Collection<String> permissions = commandMeta.getPermissions();
        if (!permissions.isEmpty()) {
            this.setPermission(String.join(";", permissions));
        }
    }
    
    public boolean testPermissionSilent(@NotNull final CommandSender target) {
        final RequiredPermissions requiredPermissions = RequiredPermissions.of(this.commandSection.meta(), new BukkitSender(target));
        return requiredPermissions.isEmpty();
    }
    
    public boolean testPermission(@NotNull final CommandSender target) {
        final RequiredPermissions requiredPermissions = RequiredPermissions.of(this.commandSection.meta(), new BukkitSender(target));
        if (requiredPermissions.isEmpty()) {
            return true;
        }
        final boolean handled = this.noPermissionHandler.apply(target, requiredPermissions);
        if (handled) {
            return false;
        }
        target.sendMessage(SimpleBlockedCommand.NO_PERMISSION_BUKKIT_MESSAGE);
        return false;
    }
    
    static {
        NO_PERMISSION_BUKKIT_MESSAGE = ChatColor.RED + "I'm sorry, but you do not have permission to perform this command. Please contact the server administrators if you believe that this is a mistake.";
    }
}
