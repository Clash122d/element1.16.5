// 
// Decompiled by Procyon v0.6.0
// 

package com.meldiron.commandsync;

import java.util.Objects;
import lombok.Generated;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.FileOutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import org.bukkit.command.CommandExecutor;
import com.meldiron.commandsync.commands.CommandSynchronize;
import java.net.InetAddress;
import java.util.Collections;
import java.util.ArrayList;
import com.meldiron.commandsync.client.ClientThread;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandSync extends JavaPlugin
{
    private final List<String> commonCommandsQueue;
    private ClientThread client;
    private int commandCount;
    private final String spacer = "@#@";
    private Debugger debugger;
    public static CommandSync commandSync;
    
    public CommandSync() {
        this.commonCommandsQueue = Collections.synchronizedList(new ArrayList<String>());
        this.commandCount = 0;
    }
    
    public void onEnable() {
        CommandSync.commandSync = this;
        final String[] data = this.loadConfig();
        if (data[3].equals("UNSET") || data[4].equals("UNSET")) {
            this.debugger.debug("THE CONFIG FILE CONTAINS UNSET VALUES - YOU MUST FIX THEM BEFORE THE PLUGIN WILL WORK !!! ");
            return;
        }
        try {
            (this.client = new ClientThread(this, InetAddress.getByName(data[0]), Integer.parseInt(data[1]), Integer.parseInt(data[2]), data[3], data[4])).start();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.getCommand("sync").setExecutor((CommandExecutor)new CommandSynchronize(this));
    }
    
    public void onDisable() {
        this.debugger.close();
    }
    
    private String[] loadConfig() {
        final String[] defaults = { "ip=localhost", "port=9190", "heartbeat=1000", "name=UNSET", "pass=UNSET", "debug=false" };
        final String[] data = new String[defaults.length];
        try {
            final File folder = this.getDataFolder();
            if (!folder.exists()) {
                folder.mkdir();
            }
            final File file = new File(folder, "config.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
            final BufferedReader br = new BufferedReader(new FileReader(file));
            for (int i = 0; i < defaults.length; ++i) {
                final String l = br.readLine();
                if (l == null || l.isEmpty()) {
                    data[i] = defaults[i].split("=")[1];
                }
                else {
                    data[i] = l.split("=")[1];
                    defaults[i] = l;
                }
            }
            br.close();
            file.delete();
            file.createNewFile();
            final PrintStream ps = new PrintStream(new FileOutputStream(file));
            for (final String aDefault : defaults) {
                ps.println(aDefault);
            }
            ps.close();
            (this.debugger = new Debugger(this, Boolean.valueOf(data[5]))).debug("Configuration file loaded.");
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return data;
    }
    
    @Generated
    public List<String> getCommonCommandsQueue() {
        return this.commonCommandsQueue;
    }
    
    @Generated
    public ClientThread getClient() {
        return this.client;
    }
    
    @Generated
    public int getCommandCount() {
        return this.commandCount;
    }
    
    @Generated
    public String getSpacer() {
        Objects.requireNonNull(this);
        return "@#@";
    }
    
    @Generated
    public Debugger getDebugger() {
        return this.debugger;
    }
    
    @Generated
    public void setCommandCount(final int commandCount) {
        this.commandCount = commandCount;
    }
}
