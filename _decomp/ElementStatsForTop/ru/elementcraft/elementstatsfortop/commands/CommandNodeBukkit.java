// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import org.bukkit.command.CommandSender;

public abstract class CommandNodeBukkit extends CommandNode<CommandSender>
{
    protected final ConfigManager configManager;
    protected final String permission;
    
    public CommandNodeBukkit(final ConfigManager configManager, final CommandNodeBukkit root, final String name, final List<String> aliases, final String permission) {
        super(root, name, aliases);
        this.configManager = configManager;
        this.permission = permission;
    }
    
    public CommandNodeBukkit(final ConfigManager configManager, final CommandNodeBukkit root, final String name, final String permission) {
        this(configManager, root, name, Collections.emptyList(), permission);
    }
    
    public CommandNodeBukkit(final ConfigManager configManager, final CommandNodeBukkit root, final String name, final List<String> aliases) {
        this(configManager, root, name, aliases, null);
    }
    
    public CommandNodeBukkit(final ConfigManager configManager, final CommandNodeBukkit root, final String name) {
        this(configManager, root, name, Collections.emptyList());
    }
    
    @Override
    public void onExecuteException(final CommandSender sender, final String[] args, final Exception e) {
        e.printStackTrace();
    }
    
    @Override
    public Collection<String> onSuggestException(final CommandSender sender, final String[] args, final Exception e) {
        e.printStackTrace();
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
        final List<String> descs = this.getDescription();
        if (descs != null) {
            for (final String text : descs) {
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
