// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code;

import org.bukkit.command.PluginCommand;
import java.util.Iterator;
import org.bukkit.command.TabCompleter;
import xuan.cat.fartherviewdistance.code.command.CommandSuggest;
import org.bukkit.command.CommandExecutor;
import xuan.cat.fartherviewdistance.code.command.Command;
import org.bukkit.event.Listener;
import org.bukkit.World;
import org.bukkit.entity.Player;
import xuan.cat.fartherviewdistance.code.branch.v19.Branch_19_Minecraft;
import xuan.cat.fartherviewdistance.code.branch.v19.Branch_19_Packet;
import xuan.cat.fartherviewdistance.code.branch.v18.Branch_18_Minecraft;
import xuan.cat.fartherviewdistance.code.branch.v18.Branch_18_Packet;
import xuan.cat.fartherviewdistance.code.branch.v17.Branch_17_Minecraft;
import xuan.cat.fartherviewdistance.code.branch.v17.Branch_17_Packet;
import xuan.cat.fartherviewdistance.code.branch.v16.Branch_16_Minecraft;
import xuan.cat.fartherviewdistance.code.branch.v16.Branch_16_Packet;
import xuan.cat.fartherviewdistance.code.branch.v15.Branch_15_Minecraft;
import xuan.cat.fartherviewdistance.code.branch.v15.Branch_15_Packet;
import xuan.cat.fartherviewdistance.code.data.viewmap.ViewShape;
import xuan.cat.fartherviewdistance.code.branch.v14.Branch_14_Minecraft;
import xuan.cat.fartherviewdistance.code.branch.v14.Branch_14_Packet;
import org.bukkit.Bukkit;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;
import xuan.cat.fartherviewdistance.api.branch.BranchPacket;
import xuan.cat.fartherviewdistance.code.data.ConfigData;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class ChunkIndex extends JavaPlugin
{
    private static Plugin plugin;
    private static ChunkServer chunkServer;
    private static ConfigData configData;
    private static BranchPacket branchPacket;
    private static BranchMinecraft branchMinecraft;
    
    public void onEnable() {
        ((ChunkIndex)(ChunkIndex.plugin = (Plugin)this)).saveDefaultConfig();
        ChunkIndex.configData = new ConfigData(this, this.getConfig());
        final String bukkitVersion = Bukkit.getBukkitVersion();
        if (bukkitVersion.matches("^1\\.14[^0-9].*$")) {
            ChunkIndex.branchPacket = new Branch_14_Packet();
            ChunkIndex.branchMinecraft = new Branch_14_Minecraft();
            ChunkIndex.chunkServer = new ChunkServer(ChunkIndex.configData, (Plugin)this, ViewShape.SQUARE, ChunkIndex.branchMinecraft, ChunkIndex.branchPacket);
        }
        else if (bukkitVersion.matches("^1\\.15\\D.*$")) {
            ChunkIndex.branchPacket = new Branch_15_Packet();
            ChunkIndex.branchMinecraft = new Branch_15_Minecraft();
            ChunkIndex.chunkServer = new ChunkServer(ChunkIndex.configData, (Plugin)this, ViewShape.SQUARE, ChunkIndex.branchMinecraft, ChunkIndex.branchPacket);
        }
        else if (bukkitVersion.matches("^1\\.16\\D.*$")) {
            ChunkIndex.branchPacket = new Branch_16_Packet();
            ChunkIndex.branchMinecraft = new Branch_16_Minecraft();
            ChunkIndex.chunkServer = new ChunkServer(ChunkIndex.configData, (Plugin)this, ViewShape.SQUARE, ChunkIndex.branchMinecraft, ChunkIndex.branchPacket);
        }
        else if (bukkitVersion.matches("^1\\.17\\D.*$")) {
            ChunkIndex.branchPacket = new Branch_17_Packet();
            ChunkIndex.branchMinecraft = new Branch_17_Minecraft();
            ChunkIndex.chunkServer = new ChunkServer(ChunkIndex.configData, (Plugin)this, ViewShape.SQUARE, ChunkIndex.branchMinecraft, ChunkIndex.branchPacket);
        }
        else if (bukkitVersion.matches("^1\\.18\\D.*$")) {
            ChunkIndex.branchPacket = new Branch_18_Packet();
            ChunkIndex.branchMinecraft = new Branch_18_Minecraft();
            ChunkIndex.chunkServer = new ChunkServer(ChunkIndex.configData, (Plugin)this, ViewShape.ROUND, ChunkIndex.branchMinecraft, ChunkIndex.branchPacket);
        }
        else {
            if (!bukkitVersion.matches("^1\\.19\\D.*$")) {
                throw new IllegalArgumentException("Unsupported MC version: " + bukkitVersion);
            }
            ChunkIndex.branchPacket = new Branch_19_Packet();
            ChunkIndex.branchMinecraft = new Branch_19_Minecraft();
            ChunkIndex.chunkServer = new ChunkServer(ChunkIndex.configData, (Plugin)this, ViewShape.ROUND, ChunkIndex.branchMinecraft, ChunkIndex.branchPacket);
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            ChunkIndex.chunkServer.initView(player);
        }
        for (final World world : Bukkit.getWorlds()) {
            ChunkIndex.chunkServer.initWorld(world);
        }
        Bukkit.getPluginManager().registerEvents((Listener)new ChunkEvent(ChunkIndex.chunkServer, ChunkIndex.branchPacket, ChunkIndex.branchMinecraft), (Plugin)this);
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            ChunkPlaceholder.registerPlaceholder();
        }
        final PluginCommand command = this.getCommand("viewdistance");
        if (command != null) {
            command.setExecutor((CommandExecutor)new Command(ChunkIndex.chunkServer, ChunkIndex.configData));
            command.setTabCompleter((TabCompleter)new CommandSuggest(ChunkIndex.chunkServer, ChunkIndex.configData));
        }
    }
    
    public void onDisable() {
        if (ChunkIndex.chunkServer != null) {
            ChunkIndex.chunkServer.close();
        }
    }
    
    public static ChunkServer getChunkServer() {
        return ChunkIndex.chunkServer;
    }
    
    public static ConfigData getConfigData() {
        return ChunkIndex.configData;
    }
    
    public static Plugin getPlugin() {
        return ChunkIndex.plugin;
    }
}
