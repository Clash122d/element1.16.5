// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands;

import java.util.Iterator;
import java.util.Collection;
import java.util.logging.Level;
import java.util.Collections;
import java.util.List;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import org.bukkit.command.CommandSender;

public abstract class CommandNodeBukkit extends CommandNode<CommandSender, String>
{
    protected final LangHelper plugin;
    protected final ConfigManager configManager;
    protected final String permission;
    
    public CommandNodeBukkit(final LangHelper plugin, final ConfigManager configManager, final CommandNodeBukkit root, final String name, final List<String> aliases, final String permission) {
        super(root, name, aliases);
        this.plugin = plugin;
        this.configManager = configManager;
        this.permission = permission;
    }
    
    public CommandNodeBukkit(final LangHelper plugin, final ConfigManager configManager, final CommandNodeBukkit root, final String name, final String permission) {
        this(plugin, configManager, root, name, Collections.emptyList(), permission);
    }
    
    public CommandNodeBukkit(final LangHelper plugin, final ConfigManager configManager, final CommandNodeBukkit root, final String name, final List<String> aliases) {
        this(plugin, configManager, root, name, aliases, null);
    }
    
    public CommandNodeBukkit(final LangHelper plugin, final ConfigManager configManager, final CommandNodeBukkit root, final String name) {
        this(plugin, configManager, root, name, Collections.emptyList());
    }
    
    @Override
    public void onExecuteException(final CommandSender sender, final String[] args, final Exception e) {
        this.plugin.getLogger().log(Level.SEVERE, "Failed to execute command", e);
    }
    
    @Override
    public Collection<String> onSuggestException(final CommandSender sender, final String[] args, final Exception e) {
        this.plugin.getLogger().log(Level.SEVERE, "Failed to execute tab complete", e);
        return (Collection<String>)Collections.emptyList();
    }
    
    @Override
    public void onPermissionFailedExecute(final CommandSender sender, final String[] args) {
        sender.sendMessage(this.configManager.getMessage("do_not_have_permissions"));
    }
    
    @Override
    public Collection<String> onPermissionFailedSuggest(final CommandSender sender, final String[] args) {
        return (Collection<String>)Collections.emptyList();
    }
    
    @Override
    public boolean hasPermission(final CommandSender sender) {
        return this.permission == null || sender.hasPermission(this.permission);
    }
    
    public void sendCurrentHelp(final CommandSender sender) {
        final List<String> description = this.getDescription(sender);
        if (description != null) {
            for (final String text : description) {
                sender.sendMessage(text);
            }
        }
    }
    
    public void sendHelp(final CommandSender sender) {
        for (final String text : this.getDescriptionListFromRoot(sender)) {
            sender.sendMessage(text);
        }
    }
}
