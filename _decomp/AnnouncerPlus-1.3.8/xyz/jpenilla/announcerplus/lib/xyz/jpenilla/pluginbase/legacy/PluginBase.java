// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import org.bukkit.event.EventHandler;
import io.papermc.paper.threadedregions.RegionizedServerInitEvent;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.nio.file.Path;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.compatability.PlaceholderAPIHook;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class PluginBase extends JavaPlugin
{
    private static PluginBase instance;
    private Chat chat;
    private PlaceholderAPIHook placeholderApi;
    private BukkitAudiences audiences;
    private final MiniMessage miniMessage;
    private Path dataPath;
    private final Queue<Runnable> initTasks;
    
    public PluginBase() {
        this.placeholderApi = null;
        this.initTasks = new ConcurrentLinkedQueue<Runnable>();
        this.miniMessage = MiniMessage.miniMessage();
    }
    
    public static PluginBase instance() {
        return PluginBase.instance;
    }
    
    public final void onEnable() {
        (PluginBase.instance = this).setupInitListener();
        this.dataPath = this.getDataFolder().toPath();
        this.audiences = BukkitAudiences.create((Plugin)this);
        this.checkForPlaceholderApi();
        this.initTasks.add(this::checkForPlaceholderApi);
        this.chat = new Chat(this);
        this.enable();
    }
    
    public abstract void enable();
    
    public final void onDisable() {
        this.disable();
        PluginBase.instance = null;
        if (this.audiences != null) {
            this.audiences.close();
            this.audiences = null;
        }
    }
    
    public abstract void disable();
    
    private void checkForPlaceholderApi() {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            this.placeholderApi = new PlaceholderAPIHook();
        }
        else {
            this.placeholderApi = null;
        }
    }
    
    public Chat chat() {
        return this.chat;
    }
    
    public PlaceholderAPIHook placeholderApi() {
        return this.placeholderApi;
    }
    
    public BukkitAudiences audiences() {
        return this.audiences;
    }
    
    public MiniMessage miniMessage() {
        return this.miniMessage;
    }
    
    public Path dataPath() {
        return this.dataPath;
    }
    
    private void setupInitListener() {
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            this.getServer().getPluginManager().registerEvents((Listener)new Listener() {
                @EventHandler
                public void handle(final RegionizedServerInitEvent event) {
                    PluginBase.this.onInit();
                }
            }, (Plugin)this);
        }
        catch (final ClassNotFoundException ex) {
            this.getServer().getScheduler().runTask((Plugin)this, this::onInit);
        }
    }
    
    private void onInit() {
        Runnable task;
        while ((task = this.initTasks.poll()) != null) {
            task.run();
        }
    }
}
