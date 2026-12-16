// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import java.util.logging.Level;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.pneumaticraft.commandhandler.multiverse.CommandHandler;
import java.util.List;
import java.io.IOException;
import java.io.File;
import org.bukkit.plugin.Plugin;
import com.onarandombox.MultiverseCore.utils.DebugLog;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class MultiversePlugin extends JavaPlugin implements MVPlugin
{
    private MultiverseCore core;
    protected String logTag;
    private DebugLog debugLog;
    
    public final void onEnable() {
        final MultiverseCore theCore = (MultiverseCore)this.getServer().getPluginManager().getPlugin("Multiverse-Core");
        if (theCore == null) {
            this.getLogger().severe("Core not found! The plugin dev needs to add a dependency!");
            this.getLogger().severe("Disabling!");
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        if (theCore.getProtocolVersion() < this.getProtocolVersion()) {
            this.getLogger().severe("You need a newer version of Multiverse-Core!");
            this.getLogger().severe("Disabling!");
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        this.setCore(theCore);
        this.getServer().getLogger().info(String.format("%s - Version %s enabled - By %s", this.getDescription().getName(), this.getDescription().getVersion(), this.getAuthors()));
        this.getDataFolder().mkdirs();
        final File debugLogFile = new File(this.getDataFolder(), "debug.log");
        try {
            debugLogFile.createNewFile();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        (this.debugLog = new DebugLog(this.getDescription().getName(), this.getDataFolder() + File.separator + "debug.log")).setTag(String.format("[%s-Debug]", this.getDescription().getName()));
        this.onPluginEnable();
    }
    
    protected String getAuthors() {
        String authors = "";
        final List<String> auths = this.getDescription().getAuthors();
        if (auths.size() == 0) {
            return "";
        }
        if (auths.size() == 1) {
            return auths.get(0);
        }
        for (int i = 0; i < auths.size(); ++i) {
            if (i == this.getDescription().getAuthors().size() - 1) {
                authors = String.valueOf(authors) + " and " + this.getDescription().getAuthors().get(i);
            }
            else {
                authors = String.valueOf(authors) + ", " + this.getDescription().getAuthors().get(i);
            }
        }
        return authors.substring(2);
    }
    
    protected abstract void onPluginEnable();
    
    protected abstract void registerCommands(final CommandHandler p0);
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!this.isEnabled()) {
            sender.sendMessage("This plugin is Disabled!");
            return true;
        }
        final ArrayList<String> allArgs = new ArrayList<String>(args.length + 1);
        allArgs.add(command.getName());
        allArgs.addAll(Arrays.asList(args));
        return this.getCore().getCommandHandler().locateAndRunCommand(sender, allArgs);
    }
    
    public void log(final Level level, final String msg) {
        final int debugLevel = this.getCore().getMVConfig().getGlobalDebug();
        if ((level == Level.FINE && debugLevel >= 1) || (level == Level.FINER && debugLevel >= 2) || (level == Level.FINEST && debugLevel >= 3)) {
            this.debugLog.log(level, msg);
        }
        else if (level != Level.FINE && level != Level.FINER && level != Level.FINEST) {
            final String message = this.getLogTag() + msg;
            this.getServer().getLogger().log(level, message);
            this.debugLog.log(level, message);
        }
    }
    
    private String getLogTag() {
        if (this.logTag == null) {
            this.logTag = String.format("[%s]", this.getDescription().getName());
        }
        return this.logTag;
    }
    
    protected final void setDebugLogTag(final String tag) {
        this.debugLog.setTag(tag);
    }
    
    public final String dumpVersionInfo(final String buffer) {
        throw new UnsupportedOperationException("This is gone.");
    }
    
    public final MultiverseCore getCore() {
        if (this.core == null) {
            throw new IllegalStateException("Core is null!");
        }
        return this.core;
    }
    
    public final void setCore(final MultiverseCore core) {
        this.core = core;
    }
}
