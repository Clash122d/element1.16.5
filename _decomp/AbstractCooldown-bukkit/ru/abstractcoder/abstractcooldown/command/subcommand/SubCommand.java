// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.command.subcommand;

import org.bukkit.command.CommandSender;
import ru.abstractcoder.abstractcooldown.util.ColorUtils;

public abstract class SubCommand
{
    private final String label;
    private final int minArgs;
    private final String usage;
    
    SubCommand(final String label, final int minArgs, final String usage) {
        this.label = label;
        this.minArgs = minArgs;
        this.usage = ColorUtils.color(usage);
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public boolean checkPermission(final CommandSender sender) {
        return sender.hasPermission("AbstractCooldown." + this.label);
    }
    
    public int getMinArgs() {
        return this.minArgs;
    }
    
    public String getUsage() {
        return this.usage;
    }
    
    public abstract void execute(final CommandSender sender, final String[] args);
}
