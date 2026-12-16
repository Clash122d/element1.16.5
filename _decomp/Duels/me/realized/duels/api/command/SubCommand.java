// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.command;

import org.bukkit.command.CommandSender;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public abstract class SubCommand
{
    private final String name;
    private final String usage;
    private final String description;
    private final String permission;
    private final boolean playerOnly;
    private final int length;
    private final String[] aliases;
    
    public SubCommand(@NotNull final String name, @Nullable final String usage, @Nullable final String description, @Nullable final String permission, final boolean playerOnly, final int length, final String... aliases) {
        Objects.requireNonNull(name, "name");
        this.name = name;
        this.usage = usage;
        this.description = description;
        this.permission = permission;
        this.playerOnly = playerOnly;
        this.length = Math.max(length, 1);
        this.aliases = aliases;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getUsage() {
        return this.usage;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public boolean isPlayerOnly() {
        return this.playerOnly;
    }
    
    public int getLength() {
        return this.length;
    }
    
    public String[] getAliases() {
        return this.aliases;
    }
    
    public abstract void execute(final CommandSender p0, final String p1, final String[] p2);
}
