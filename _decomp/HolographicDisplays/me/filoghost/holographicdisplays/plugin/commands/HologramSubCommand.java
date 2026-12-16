// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands;

import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import java.util.Locale;
import java.util.Collections;
import java.util.Arrays;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommand;

public abstract class HologramSubCommand implements SubCommand
{
    private final String name;
    private final List<String> aliases;
    private final String permission;
    private String usageArgs;
    private int minArgs;
    private List<String> description;
    private boolean showInHelpCommand;
    
    protected HologramSubCommand(final String name, final String... aliases) {
        this.name = name;
        this.aliases = ((aliases != null) ? Arrays.asList(aliases) : Collections.emptyList());
        this.permission = "holographicdisplays.command." + name.toLowerCase(Locale.ROOT);
        this.showInHelpCommand = true;
    }
    
    public final String getFullUsageText(final CommandContext context) {
        return "/" + context.getRootLabel() + " " + this.name + ((this.usageArgs != null) ? (" " + this.usageArgs) : "");
    }
    
    @Override
    public final String getName() {
        return this.name;
    }
    
    @Override
    public final String getPermission() {
        return this.permission;
    }
    
    @Override
    public final String getPermissionMessage() {
        return null;
    }
    
    @Override
    public final String getUsageArgs() {
        return this.usageArgs;
    }
    
    public final void setUsageArgs(final String usageArgs) {
        this.usageArgs = usageArgs;
    }
    
    @Override
    public final int getMinArgs() {
        return this.minArgs;
    }
    
    public final void setMinArgs(final int minArgs) {
        this.minArgs = minArgs;
    }
    
    @NotNull
    public final List<String> getAliases() {
        return this.aliases;
    }
    
    public final void setDescription(final String... description) {
        this.description = Arrays.asList(description);
    }
    
    public List<String> getDescription(final CommandContext context) {
        return this.description;
    }
    
    public final void setShowInHelpCommand(final boolean show) {
        this.showInHelpCommand = show;
    }
    
    public final boolean isShowInHelpCommand() {
        return this.showInHelpCommand;
    }
}
