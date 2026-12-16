// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.bukkit.Location;
import org.by1337.blib.BLib;
import java.util.Collections;
import java.util.Objects;
import org.by1337.blib.configuration.YamlContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class DefaultCommand
{
    private String cmd;
    @Nullable
    private String permission;
    private String usage;
    @Nullable
    private String successfulCompletion;
    private List<String> aliases;
    private BukkitCommand bukkitCommand;
    protected Command<CommandSender> command;
    
    public DefaultCommand(final String cmd, @Nullable final String permission, @NotNull final String usage, @Nullable final String successfulCompletion, final List<String> aliases) {
        this.cmd = cmd;
        this.permission = permission;
        this.usage = usage;
        this.successfulCompletion = successfulCompletion;
        this.aliases = aliases;
    }
    
    public DefaultCommand(final YamlContext context, final String cmd) {
        this.cmd = cmd;
        this.permission = context.getAsString("permission", "none");
        if (this.permission.equals("none")) {
            this.permission = null;
        }
        this.usage = Objects.requireNonNull(context.getAsString("usage"));
        this.successfulCompletion = context.getAsString("successful-completion", "none");
        if (this.successfulCompletion.equals("none")) {
            this.successfulCompletion = null;
        }
        this.aliases = context.getList("aliases", String.class, Collections.emptyList());
    }
    
    public void execute(@NotNull final CommandSender sender, @NotNull final String commandLabel, @NotNull final String[] args) {
        try {
            this.command.process(sender, args);
            if (this.successfulCompletion != null) {
                BLib.getApi().getMessage().sendMsg(sender, this.successfulCompletion);
            }
        }
        catch (final CommandException e) {
            BLib.getApi().getMessage().sendMsg(sender, this.getUsage());
        }
        catch (final Exception e2) {
            BLib.getApi().getMessage().error(e2);
        }
    }
    
    public List<String> tabComplete(@NotNull final CommandSender sender, @NotNull final String alias, @NotNull final String[] args) {
        return this.command.getTabCompleter(sender, args);
    }
    
    public void register() {
        (this.bukkitCommand = new BukkitCommand(this.cmd) {
            public boolean execute(@NotNull final CommandSender sender, @NotNull final String commandLabel, @NotNull final String[] args) {
                DefaultCommand.this.execute(sender, commandLabel, args);
                return true;
            }
            
            @NotNull
            public List<String> tabComplete(@NotNull final CommandSender sender, @NotNull final String alias, @NotNull final String[] args, @Nullable final Location location) throws IllegalArgumentException {
                return DefaultCommand.this.tabComplete(sender, alias, args);
            }
        }).setAliases((List)this.aliases);
        this.bukkitCommand.setPermission(this.permission);
        BLib.getApi().getBukkitCommandRegister().register(this.bukkitCommand);
    }
    
    public void unregister() {
        BLib.getApi().getBukkitCommandRegister().unregister(this.bukkitCommand);
    }
    
    public void setCommand(final Command<CommandSender> command) {
        this.command = command;
    }
    
    public String getCmd() {
        return this.cmd;
    }
    
    @Nullable
    public String getPermission() {
        return this.permission;
    }
    
    @NotNull
    public String getUsage() {
        return this.usage;
    }
    
    @Nullable
    public String getSuccessfulCompletion() {
        return this.successfulCompletion;
    }
    
    public List<String> getAliases() {
        return this.aliases;
    }
}
