// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import java.util.Optional;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Consumer;
import java.util.Objects;
import net.william278.husksync.user.CommandUser;
import java.util.HashMap;
import net.william278.husksync.HuskSync;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.Map;

public abstract class Command extends Node
{
    private final String usage;
    private final Map<String, Boolean> additionalPermissions;
    
    protected Command(@NotNull final String name, @NotNull final List<String> aliases, @NotNull final String usage, @NotNull final HuskSync plugin) {
        super(name, aliases, plugin);
        this.usage = usage;
        this.additionalPermissions = new HashMap<String, Boolean>();
    }
    
    @Override
    public final void onExecuted(@NotNull final CommandUser executor, @NotNull final String[] args) {
        if (!executor.hasPermission(this.getPermission(new String[0]))) {
            final Optional<MineDown> locale = this.plugin.getLocales().getLocale("error_no_permission");
            Objects.requireNonNull(executor);
            locale.ifPresent(executor::sendMessage);
            return;
        }
        this.plugin.runAsync(() -> this.execute(executor, args));
    }
    
    public abstract void execute(@NotNull final CommandUser p0, @NotNull final String[] p1);
    
    @NotNull
    public final String getRawUsage() {
        return this.usage;
    }
    
    @NotNull
    public final String getUsage() {
        return "/" + this.getName() + " " + this.getRawUsage();
    }
    
    public final void addAdditionalPermissions(@NotNull final Map<String, Boolean> permissions) {
        permissions.forEach((permission, value) -> this.additionalPermissions.put(this.getPermission(permission), value));
    }
    
    @NotNull
    public final Map<String, Boolean> getAdditionalPermissions() {
        return this.additionalPermissions;
    }
    
    @NotNull
    public String getDescription() {
        return this.plugin.getLocales().getRawLocale(this.getName() + "_command_description").orElse(this.getUsage());
    }
    
    @NotNull
    public final HuskSync getPlugin() {
        return this.plugin;
    }
}
