// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import net.william278.husksync.libraries.annotations.Nullable;
import org.bukkit.plugin.PluginManager;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Map;
import net.william278.husksync.libraries.commodore.CommodoreProvider;
import org.bukkit.permissions.PermissionDefault;
import java.util.function.Predicate;
import java.util.Objects;
import org.bukkit.permissions.Permission;
import net.william278.husksync.user.CommandUser;
import net.william278.husksync.HuskSync;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.BukkitHuskSync;
import org.bukkit.command.Command;

public class BukkitCommand extends Command
{
    private final BukkitHuskSync plugin;
    private final net.william278.husksync.command.Command command;
    
    public BukkitCommand(@NotNull final net.william278.husksync.command.Command command, @NotNull final BukkitHuskSync plugin) {
        super(command.getName(), command.getDescription(), command.getUsage(), (List)command.getAliases());
        this.command = command;
        this.plugin = plugin;
    }
    
    public boolean execute(@NotNull final CommandSender sender, @NotNull final String commandLabel, @NotNull final String[] args) {
        final net.william278.husksync.command.Command command = this.command;
        CommandUser executor;
        if (sender instanceof final Player p) {
            executor = BukkitUser.adapt(p, this.plugin);
        }
        else {
            executor = this.plugin.getConsole();
        }
        command.onExecuted(executor, args);
        return true;
    }
    
    @NotNull
    public List<String> tabComplete(@NotNull final CommandSender sender, @NotNull final String alias, @NotNull final String[] args) throws IllegalArgumentException {
        final net.william278.husksync.command.Command command = this.command;
        if (!(command instanceof TabProvider)) {
            return List.of();
        }
        final TabProvider provider = (TabProvider)command;
        CommandUser commandUser;
        if (sender instanceof final Player p) {
            commandUser = BukkitUser.adapt(p, this.plugin);
        }
        else {
            commandUser = this.plugin.getConsole();
        }
        final CommandUser user = commandUser;
        if (this.getPermission() == null || user.hasPermission(this.getPermission())) {
            return provider.getSuggestions(user, args);
        }
        return List.of();
    }
    
    public void register() {
        this.plugin.getCommandRegistrar().getServerCommandMap().register("husksync", (Command)this);
        addPermission(this.plugin, this.command.getPermission(new String[0]), this.command.getUsage(), getPermissionDefault(this.command.isOperatorCommand()), new Permission[0]);
        final List<Permission> childNodes = this.command.getAdditionalPermissions().entrySet().stream().map(entry -> addPermission(this.plugin, entry.getKey(), "", getPermissionDefault(entry.getValue()), new Permission[0])).filter(Objects::nonNull).toList();
        if (!childNodes.isEmpty()) {
            addPermission(this.plugin, this.command.getPermission("*"), this.command.getUsage(), PermissionDefault.FALSE, (Permission[])childNodes.toArray(new Permission[0]));
        }
        if (CommodoreProvider.isSupported() && this.plugin.getSettings().doBrigadierTabCompletion()) {
            BrigadierUtil.registerCommodore(this.plugin, this, this.command);
        }
    }
    
    @Nullable
    protected static Permission addPermission(@NotNull final BukkitHuskSync plugin, @NotNull final String node, @NotNull final String description, @NotNull final PermissionDefault permissionDefault, @NotNull final Permission... children) {
        final Map<String, Boolean> childNodes = Arrays.stream(children).map((Function<? super Permission, ?>)Permission::getName).collect(HashMap::new, (map, child) -> map.put(child, true), HashMap::putAll);
        final PluginManager manager = plugin.getServer().getPluginManager();
        if (manager.getPermission(node) != null) {
            return null;
        }
        Permission permission;
        if (description.isEmpty()) {
            permission = new Permission(node, permissionDefault, (Map)childNodes);
        }
        else {
            permission = new Permission(node, description, permissionDefault, (Map)childNodes);
        }
        manager.addPermission(permission);
        return permission;
    }
    
    @NotNull
    protected static PermissionDefault getPermissionDefault(final boolean isOperatorCommand) {
        return isOperatorCommand ? PermissionDefault.OP : PermissionDefault.TRUE;
    }
    
    public enum Type
    {
        HUSKSYNC_COMMAND((Function<BukkitHuskSync, net.william278.husksync.command.Command>)HuskSyncCommand::new), 
        USERDATA_COMMAND((Function<BukkitHuskSync, net.william278.husksync.command.Command>)UserDataCommand::new), 
        INVENTORY_COMMAND((Function<BukkitHuskSync, net.william278.husksync.command.Command>)InventoryCommand::new), 
        ENDER_CHEST_COMMAND((Function<BukkitHuskSync, net.william278.husksync.command.Command>)EnderChestCommand::new);
        
        public final Function<BukkitHuskSync, net.william278.husksync.command.Command> commandSupplier;
        
        private Type(final Function<BukkitHuskSync, net.william278.husksync.command.Command> supplier) {
            this.commandSupplier = supplier;
        }
        
        @NotNull
        public net.william278.husksync.command.Command createCommand(@NotNull final BukkitHuskSync plugin) {
            return this.commandSupplier.apply(plugin);
        }
        
        public static void registerCommands(@NotNull final BukkitHuskSync plugin) {
            Arrays.stream(values()).map(type -> type.createCommand(plugin)).forEach(command -> new BukkitCommand(command, plugin).register());
        }
    }
}
