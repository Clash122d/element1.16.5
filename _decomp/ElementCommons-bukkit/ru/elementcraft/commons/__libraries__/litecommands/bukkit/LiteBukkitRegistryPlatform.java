// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.command.FindResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ExecuteResult;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.litecommands.platform.SuggestionListener;
import ru.elementcraft.commons.__libraries__.litecommands.platform.ExecuteListener;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.lang.reflect.Field;
import org.bukkit.command.SimpleCommandMap;
import java.util.HashSet;
import org.bukkit.Server;
import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import org.bukkit.command.Command;
import java.util.Map;
import org.bukkit.command.CommandMap;
import java.util.Set;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;

class LiteBukkitRegistryPlatform implements RegistryPlatform<CommandSender>
{
    private final Set<String> commands;
    private final CommandMap commandMap;
    private final Map<String, Command> knownCommands;
    private final String fallbackPrefix;
    private ExecuteResultHandler<CommandSender> executeResultHandler;
    private final boolean nativePermissions;
    
    LiteBukkitRegistryPlatform(final Server server, final String fallbackPrefix, final boolean nativePermissions) {
        this.commands = new HashSet<String>();
        this.executeResultHandler = new ExecuteResultHandler<CommandSender>();
        this.fallbackPrefix = fallbackPrefix;
        this.nativePermissions = nativePermissions;
        try {
            final Field commandMapField = server.getClass().getDeclaredField("commandMap");
            commandMapField.setAccessible(true);
            this.commandMap = (CommandMap)commandMapField.get(server);
            final Field knownCommandMapField = SimpleCommandMap.class.getDeclaredField("knownCommands");
            knownCommandMapField.setAccessible(true);
            this.knownCommands = (Map)knownCommandMapField.get(this.commandMap);
        }
        catch (final NoSuchFieldException | IllegalAccessException exception) {
            throw new RuntimeException(exception);
        }
    }
    
    @Override
    public void registerListener(final CommandSection<CommandSender> command, final ExecuteListener<CommandSender> executeListener, final SuggestionListener<CommandSender> suggestionListener) {
        final SimpleCommand bukkitSimpleCommand = this.createCommand(command, executeListener, suggestionListener);
        this.commandMap.register(command.getName(), this.fallbackPrefix, (Command)bukkitSimpleCommand);
        this.commands.add(command.getName());
        this.commands.addAll(command.getAliases());
    }
    
    private SimpleCommand createCommand(final CommandSection<CommandSender> command, final ExecuteListener<CommandSender> executeListener, final SuggestionListener<CommandSender> suggestionListener) {
        if (!this.nativePermissions) {
            return new SimpleCommand(command, executeListener, suggestionListener);
        }
        final BukkitNoPermission noPermissionHandler = (BukkitNoPermission)((sender, requiredPermissions) -> {
            new LiteInvocation(new BukkitSender(sender), command.getName(), command.getName(), new String[0]);
            final LiteInvocation liteInvocation;
            final LiteInvocation invocation = liteInvocation;
            try {
                this.executeResultHandler.handleResult(sender, invocation, ExecuteResult.invalid(null, requiredPermissions), requiredPermissions);
                return Boolean.valueOf(true);
            }
            catch (final IllegalStateException exception) {
                return Boolean.valueOf(false);
            }
        });
        return new SimpleBlockedCommand(command, executeListener, suggestionListener, noPermissionHandler);
    }
    
    @Override
    public void unregisterListener(final CommandSection<CommandSender> command) {
        this.knownCommands.remove(command.getName());
        this.commands.remove(command.getName());
        for (final String alias : command.getAliases()) {
            this.knownCommands.remove(alias);
            this.commands.remove(alias);
        }
    }
    
    @Override
    public void unregisterAll() {
        for (final String command : this.commands) {
            this.knownCommands.remove(command);
        }
        this.commands.clear();
    }
    
    void setExecuteResultHandler(final ExecuteResultHandler<CommandSender> executeResultHandler) {
        this.executeResultHandler = executeResultHandler;
    }
}
