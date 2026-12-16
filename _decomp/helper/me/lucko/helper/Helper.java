// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper;

import org.bukkit.World;
import org.bukkit.command.CommandSender;
import java.util.Optional;
import javax.annotation.Nullable;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.plugin.ServicesManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import me.lucko.helper.internal.LoaderUtils;
import me.lucko.helper.plugin.HelperPlugin;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class Helper
{
    public static HelperPlugin hostPlugin() {
        return LoaderUtils.getPlugin();
    }
    
    public static Server server() {
        return Bukkit.getServer();
    }
    
    public static ConsoleCommandSender console() {
        return server().getConsoleSender();
    }
    
    public static PluginManager plugins() {
        return server().getPluginManager();
    }
    
    public static ServicesManager services() {
        return server().getServicesManager();
    }
    
    public static BukkitScheduler bukkitScheduler() {
        return server().getScheduler();
    }
    
    @Nullable
    public static <T> T serviceNullable(final Class<T> clazz) {
        return Services.get(clazz).orElse(null);
    }
    
    public static <T> Optional<T> service(final Class<T> clazz) {
        return Services.get(clazz);
    }
    
    public static void executeCommand(final String command) {
        server().dispatchCommand((CommandSender)console(), command);
    }
    
    @Nullable
    public static World worldNullable(final String name) {
        return server().getWorld(name);
    }
    
    public static Optional<World> world(final String name) {
        return Optional.ofNullable(worldNullable(name));
    }
    
    private Helper() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
