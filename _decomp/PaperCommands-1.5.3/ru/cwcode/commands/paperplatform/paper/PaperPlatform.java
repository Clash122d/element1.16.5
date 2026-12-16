// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.paper;

import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import ru.cwcode.commands.api.Sender;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.PluginCommand;
import java.util.List;
import java.util.ArrayList;
import ru.cwcode.cwutils.collections.CollectionUtils;
import java.util.Collection;
import ru.cwcode.cwutils.reflection.ReflectionUtils;
import org.bukkit.command.CommandMap;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import ru.cwcode.commands.api.CommandsAPI;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.logger.PaperLogger;
import ru.cwcode.commands.paperplatform.PaperMain;
import ru.cwcode.commands.Command;
import java.util.HashMap;
import ru.cwcode.cwutils.logger.Logger;
import ru.cwcode.commands.api.Platform;

public class PaperPlatform extends Platform
{
    private final Logger logger;
    HashMap<String, Command> registeredCommands;
    
    public PaperPlatform() {
        this.logger = new PaperLogger(PaperMain.plugin);
        this.registeredCommands = new HashMap<String, Command>();
    }
    
    public HashMap<String, Command> registeredCommands() {
        return this.registeredCommands;
    }
    
    @Override
    public Logger getLogger() {
        return this.logger;
    }
    
    @Override
    public void registerCommand(final Command command) {
        final PluginCommand pluginCommand = Bukkit.getPluginCommand(command.getName());
        if (pluginCommand == null) {
            this.logger.warn(CommandsAPI.l10n.get("paperPlatform.commandIsNotRegistered", command.getName()));
            return;
        }
        final PaperCommand paperCommand = new PaperCommand(command);
        pluginCommand.setExecutor((CommandExecutor)paperCommand.getCommandParser());
        pluginCommand.setTabCompleter((TabCompleter)paperCommand.getTabCompleter());
        final CommandMap commandMap = ReflectionUtils.getFieldValue(Bukkit.getPluginManager(), "commandMap", CommandMap.class);
        final Plugin plugin = pluginCommand.getPlugin();
        if (!command.aliases().isEmpty()) {
            command.aliases(new ArrayList<String>((Collection<? extends String>)CollectionUtils.combine(pluginCommand.getAliases(), command.aliases())));
            this.registerNewAliases(command, (org.bukkit.command.Command)pluginCommand, commandMap, plugin);
        }
        if (pluginCommand.getDescription().isEmpty()) {
            pluginCommand.setDescription(command.description());
        }
        if (pluginCommand.getPermission() == null) {
            pluginCommand.setPermission(command.getPermission());
        }
    }
    
    private void registerNewAliases(final Command command, final org.bukkit.command.Command paperCommand, final CommandMap commandMap, final Plugin plugin) {
        try {
            final Field activeAliases = paperCommand.getClass().getSuperclass().getDeclaredField("activeAliases");
            activeAliases.setAccessible(true);
            ((List)activeAliases.get(paperCommand)).addAll(command.aliases());
            final Field aliasesField = paperCommand.getClass().getSuperclass().getDeclaredField("aliases");
            aliasesField.setAccessible(true);
            ((List)aliasesField.get(paperCommand)).addAll(command.aliases());
            final Method registerAlias = commandMap.getClass().getMethod("register", String.class, org.bukkit.command.Command.class);
            registerAlias.setAccessible(true);
            registerAlias.invoke(commandMap, plugin.getName(), paperCommand);
            this.registeredCommands.put(command.getName(), command);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException | NoSuchFieldException e) {
            this.logger.warn(CommandsAPI.l10n.get("paperPlatform.cannotRegisterAliases", command.getName()));
        }
    }
    
    @Override
    public void handleExecutionException(final Exception exception, final Command command, final Sender sender) {
        if (exception instanceof MessageReturn) {
            final MessageReturn messageReturn = (MessageReturn)exception;
            if (messageReturn.isStyled()) {
                sender.sendMessage(messageReturn.getComponentMessage());
            }
            else {
                sender.sendMessage(messageReturn.getComponentMessage().color(command.getColorScheme().main()));
            }
            return;
        }
        if (exception instanceof TargetableMessageReturn) {
            sender.sendMessage(((TargetableMessageReturn)exception).getMessage(((PaperSender)sender).getCommandSender()));
            return;
        }
        String localizedMessage = exception.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = CommandsAPI.l10n.get("paperPlatform.unknownError", new Object[0]);
        }
        sender.sendMessage(Component.text(localizedMessage, command.getColorScheme().main()));
        CommandsAPI.getPlatform().getLogger().warn(CommandsAPI.l10n.get("paperPlatform.executionError", this.getClass().getName()));
        exception.printStackTrace();
    }
}
