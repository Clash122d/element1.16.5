// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.InputStreamReader;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import lonelibs.dev.lone.fastnbt.Metrics;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.inventory.ItemStack;

public class NBT
{
    public static ICompoundTag compound;
    public static ICraftItemStack item;
    public static IListTag list;
    public static INBTIO streamTools;
    public static IDataComponents dataComponents;
    
    public static boolean isInstanceOfCraftItemStack(final ItemStack itemStack) {
        return NBT.item.isInstanceOfCraftItemStack(itemStack);
    }
    
    private static void initMetrics() {
        try {
            final Plugin plugin = getPlugin();
            if (plugin instanceof JavaPlugin) {
                new Metrics(plugin, 10);
                return;
            }
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
        Bukkit.getServer().getLogger().info("[FastNBT] Failed to initialize metrics.");
    }
    
    @Nullable
    protected static Plugin getPlugin() {
        final ClassLoader classLoader = NBT.class.getClassLoader();
        final InputStream stream = classLoader.getResourceAsStream("plugin.yml");
        if (stream != null) {
            try (final InputStreamReader reader = new InputStreamReader(stream)) {
                final YamlConfiguration yaml = YamlConfiguration.loadConfiguration((Reader)reader);
                final String name = yaml.getString("name");
                if (name == null) {
                    final Plugin plugin = null;
                    reader.close();
                    return plugin;
                }
                return Bukkit.getPluginManager().getPlugin(name);
            }
            catch (final IOException ex) {}
        }
        return null;
    }
    
    static {
        initMetrics();
        try {
            NBT.compound = Implementation.find(ICompoundTag.class);
            NBT.item = Implementation.find(ICraftItemStack.class);
            NBT.list = Implementation.find(IListTag.class);
            NBT.streamTools = Implementation.find(INBTIO.class);
            if (Version.isNewerThan(Version.v1_20_4)) {
                NBT.dataComponents = Implementation.find(IDataComponents.class);
            }
        }
        catch (final Throwable ex) {
            Bukkit.getLogger().severe("This server is not compatible with FastNBT. Server: " + Bukkit.getVersion() + " (NMS: " + String.valueOf(Version.get()));
            ex.printStackTrace();
            Bukkit.shutdown();
        }
    }
}
