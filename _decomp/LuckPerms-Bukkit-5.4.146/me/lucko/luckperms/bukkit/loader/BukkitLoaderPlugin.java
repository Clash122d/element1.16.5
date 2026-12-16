// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.luckperms.bukkit.loader;

import me.lucko.luckperms.common.loader.JarInJarClassLoader;
import me.lucko.luckperms.common.loader.LoaderBootstrap;
import org.bukkit.plugin.java.JavaPlugin;

public class BukkitLoaderPlugin extends JavaPlugin
{
    private static final String JAR_NAME = "luckperms-bukkit.jarinjar";
    private static final String BOOTSTRAP_CLASS = "me.lucko.luckperms.bukkit.LPBukkitBootstrap";
    private final LoaderBootstrap plugin;
    
    public BukkitLoaderPlugin() {
        final JarInJarClassLoader loader = new JarInJarClassLoader(this.getClass().getClassLoader(), "luckperms-bukkit.jarinjar");
        this.plugin = loader.instantiatePlugin("me.lucko.luckperms.bukkit.LPBukkitBootstrap", JavaPlugin.class, this);
    }
    
    public void onLoad() {
        this.plugin.onLoad();
    }
    
    public void onEnable() {
        this.plugin.onEnable();
    }
    
    public void onDisable() {
        this.plugin.onDisable();
    }
}
