// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom.data;

import org.bukkit.plugin.java.PluginClassLoader;
import org.by1337.blib.nbt.NBT;
import org.bukkit.Location;
import org.by1337.blib.block.custom.CustomBlock;
import org.by1337.blib.util.SpacedNameKey;
import org.by1337.blib.nbt.impl.CompoundTag;

public class CustomBlockData
{
    private final CompoundTag data;
    
    public CustomBlockData(final CompoundTag data) {
        this.data = data;
    }
    
    public int getBlockX() {
        return this.data.getAsCompoundTag("info").getAsInt("x");
    }
    
    public int getBlockY() {
        return this.data.getAsCompoundTag("info").getAsInt("y");
    }
    
    public int getBlockZ() {
        return this.data.getAsCompoundTag("info").getAsInt("z");
    }
    
    public String getWorld() {
        return this.data.getAsCompoundTag("info").getAsString("world");
    }
    
    public String getPlugin() {
        return this.data.getAsCompoundTag("info").getAsString("plugin");
    }
    
    public SpacedNameKey getId() {
        return new SpacedNameKey(this.data.getAsCompoundTag("info").getAsString("id"));
    }
    
    public CompoundTag getData() {
        return this.data;
    }
    
    public static CustomBlockData create(final CustomBlock customBlock, final Location location) {
        return create(customBlock, location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    public static CustomBlockData create(final CustomBlock customBlock, final String world, final int x, final int y, final int z) {
        final CompoundTag data = new CompoundTag();
        final CompoundTag info = new CompoundTag();
        info.putString("world", world);
        info.putInt("x", x);
        info.putInt("y", y);
        info.putInt("z", z);
        info.putString("plugin", getPlugin(customBlock.getClass()));
        info.putString("id", customBlock.getId().toString());
        data.putTag("info", info);
        return new CustomBlockData(data);
    }
    
    private static String getPlugin(final Class<? extends CustomBlock> clazz) {
        final ClassLoader classLoader = clazz.getClassLoader();
        if (classLoader instanceof final PluginClassLoader pluginClassLoader) {
            return pluginClassLoader.getPlugin().getName();
        }
        return "Unknown";
    }
}
