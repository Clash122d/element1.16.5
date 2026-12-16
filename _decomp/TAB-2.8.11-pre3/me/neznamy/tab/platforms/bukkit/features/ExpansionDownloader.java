// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features;

import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import java.util.ConcurrentModificationException;
import java.io.File;
import java.util.Collection;
import me.clip.placeholderapi.PlaceholderAPI;
import me.neznamy.tab.shared.TAB;
import org.bukkit.Bukkit;
import java.util.Set;
import org.bukkit.plugin.java.JavaPlugin;

public class ExpansionDownloader
{
    private JavaPlugin plugin;
    
    public ExpansionDownloader(final JavaPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void download(final Set<String> expansions) {
        Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            Thread.sleep(5000L);
                            TAB.getInstance().debug("Used expansions: " + expansions.toString());
                            TAB.getInstance().debug("Registered expansions in PlaceholderAPI: " + PlaceholderAPI.getRegisteredIdentifiers());
                            expansions.removeAll(PlaceholderAPI.getRegisteredIdentifiers());
                            TAB.getInstance().debug("Expansions to install: " + expansions.toString());
                            if (!expansions.isEmpty()) {
                                final File expansionsFolder = new File(Bukkit.getPluginManager().getPlugin("PlaceholderAPI").getDataFolder(), "expansions");
                                final int oldExpansionDownloadedCount = expansionsFolder.listFiles().length;
                                for (final String expansion : expansions) {
                                    Bukkit.getConsoleSender().sendMessage("§d[TAB] Expansion §e" + expansion + "§d is used but not installed. Installing!");
                                    ExpansionDownloader.this.runSyncCommand("papi ecloud download " + expansion);
                                    Thread.sleep(5000L);
                                }
                                if (expansionsFolder.listFiles().length > oldExpansionDownloadedCount) {
                                    Bukkit.getConsoleSender().sendMessage("§d[TAB] Reloading PlaceholderAPI for the changes to take effect.");
                                    ExpansionDownloader.this.runSyncCommand("papi reload");
                                }
                            }
                        }
                        catch (final InterruptedException | ConcurrentModificationException ex) {}
                        catch (final Throwable e) {
                            TAB.getInstance().getErrorManager().printError("Failed to download PlaceholderAPI expansions. PlaceholderAPI version: " + Bukkit.getPluginManager().getPlugin("PlaceholderAPI").getDescription().getVersion(), e);
                        }
                    }
                }).start();
            }
        }, 1L);
    }
    
    private void runSyncCommand(final String command) {
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
                }
                catch (final Exception ex) {}
            }
        });
    }
}
